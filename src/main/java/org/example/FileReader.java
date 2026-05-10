package org.example;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileReader {
    public static List<Product> getProducts(){
        try{
            java.io.FileReader fileReader = new java.io.FileReader("src/main/resources/products.csv");
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String input;
            List<Product> ProductList = new ArrayList<>();
            while((input = bufferedReader.readLine()) != null){
                String[] csvRow = input.split("\\|");
                String ProductSKU = csvRow[0];
                String name = csvRow[1];
                double price = Double.parseDouble(csvRow[2]);
                String Department = csvRow[3];
                Product newProudct = new Product(ProductSKU, name, price, Department);
                ProductList.add(newProudct);
            }
            bufferedReader.close();
            return ProductList;
        }
        catch(IOException ex){
            System.out.println("There was a problem with the file");
        }
        return new ArrayList<>();
    }
}
