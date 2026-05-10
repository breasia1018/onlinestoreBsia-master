package org.example;

import java.util.List;
import java.util.ArrayList;

public class ProductManager {
    public static void main(String[] args) {
        List<Product> productList = FileReader.getProducts();

        for(Product e : productList) {
            System.out.printf("SKU: %s Name: %s Price: %f Department %s %n",
                    e.getSku(), e.getName(), e.getPrice(), e.getDepartment());
        }

    }
}


