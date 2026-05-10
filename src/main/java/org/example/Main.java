package org.example;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Product[] productArray = new Product[]{
                new Product("PW1431", "Wireless Facial Cleansing Brush", 29.99, "Beauty"),
                new Product("PW1432", "Matte Liquid Lipstick - Ruby Red", 14.50, "Beauty"),
                new Product("PW1433", "Hydrating Hyaluronic Acid Serum", 18.75, "Beauty"),
                new Product("PW1434", "Volumizing Mascara - Black", 11.99, "Beauty"),
                new Product("PW1435", "Rose Gold Hair Straightener", 39.99, "Beauty"),
                new Product("PW1436", "Vitamin C Brightening Cream", 22.49, "Beauty"),
                new Product("PW1437", "Argan Oil Hair Treatment", 16.95, "Beauty"),
                new Product("PW1438", "Nude Eyeshadow Palette", 27.89, "Beauty"),
                new Product("PW1439", "Silk Sleep Eye Mask", 9.99, "Beauty"),
                new Product("PW1440", "Long-Lasting Setting Spray", 13.25, "Beauty"),
                new Product("PW1441", "Waterproof Eyeliner Pen", 8.75, "Beauty"),
                new Product("PW1442", "Ceramic Curling Wand", 34.99, "Beauty"),
                new Product("PW1443", "Exfoliating Sugar Scrub - Coconut", 15.49, "Beauty"),
                new Product("PW1444", "Collagen Face Mask (5 Pack)", 12.99, "Beauty"),
                new Product("PW1445", "Gel Nail Polish Kit", 44.95, "Beauty"),
                new Product("PW1446", "Lavender Body Lotion", 10.50, "Beauty"),
                new Product("PW1447", "Makeup Brush Set (12pc)", 24.99, "Beauty"),
                new Product("PW1448", "Aloe Vera Soothing Gel", 7.99, "Beauty"),
                new Product("PW1449", "Brow Shaping Kit", 19.75, "Beauty"),
                new Product("PW1450", "LED Vanity Mirror with Lights", 59.99, "Beauty"),
        };
        ShoppingCart myCart = new ShoppingCart();
        while (true) {
            System.out.println("""
                    ╔══════════════════════════════╗
                    ║          STORE HOME          ║
                    ╚══════════════════════════════╝
                    """);
            System.out.println("\n=== WELCOME TO MY SHOP! ===");
            System.out.println("1. Display products ");
            System.out.println("2. Go to Shopping Cart ");
            System.out.println("3. Exit the store");
            System.out.println("Enter Your Option: ");

            int userInput = scanner.nextInt();
            scanner.nextLine();

            int cartInput = 0;
            boolean inCart;
            if (userInput == 1) {
                System.out.println("\n=== All Products ===");
                for (int i = 0; i < productArray.length; i++) {
                    System.out.println("SKU: " + productArray[i].getSku() + " | " + productArray[i].getName() + " | Price: $" +
                            productArray[i].getPrice() + " | Department: " + productArray[i].getDepartment());
                }
                System.out.println("\nFilter by department (or press Enter to skip):");
                String department = scanner.nextLine();

                if (!department.trim().isEmpty()) {
                    for (int x = 0; x < productArray.length; x++) {
                        if (productArray[x].getDepartment().equalsIgnoreCase(department)) {
                            System.out.println("Showing products in " + department + ": " + productArray[x].getName() + " | $" +
                                    productArray[x].getPrice());
                        }
                    }
                }
                System.out.println("\nFilter by price? (y/n)");
                String filterChoice = scanner.nextLine();
                if (filterChoice.equalsIgnoreCase("y")) {
                    System.out.print("\nEnter minimum price: ");
                    double minPrice = scanner.nextDouble();
                    System.out.print("Enter maximum price: ");
                    double maxPrice = scanner.nextDouble();

                    scanner.nextLine();

                    System.out.println("\n--- Products between $" + minPrice + " and $" + maxPrice + " ---");
                    boolean foundInRange = false;
                    for (int a = 0; a < productArray.length; a++) {
                        if (productArray[a].getPrice() >= minPrice && productArray[a].getPrice() <= maxPrice) {
                            System.out.println("SKU: " + productArray[a].getSku() + " | Name: " + productArray[a].getName() + " | $" +
                                    productArray[a].getPrice());
                            foundInRange = true;
                        }
                    }
                    if (!foundInRange) {
                        System.out.println("No products found in that price range.");
                    }
                }
                System.out.println("\nEnter items SKU to add to cart (or press Enter to go back):");
                String sku = scanner.nextLine();
                if (!sku.trim().isEmpty()) {
                    boolean foundSku = false;
                    for (int b = 0; b < productArray.length; b++) {
                        if (productArray[b].getSku().equalsIgnoreCase(sku)) {
                            System.out.println(productArray[b].getName() + " found! (Add to cart logic goes here)");
                            foundSku = true;
                            break;
                        }
                    }
                    if (!foundSku) {
                        System.out.println("SKU not found.");
                    }
                }
            } else if (userInput == 2) {
                System.out.println("Go to cart? Y/N");
                String filterChoice = scanner.nextLine();

                if (filterChoice.equalsIgnoreCase("y")) {
                    inCart = true;
                    while (inCart) {
                        System.out.println("\n╔══════════════════════════════╗");
                        System.out.println("║          YOUR CART           ║");
                        System.out.println("╚══════════════════════════════╝");
                        myCart.displayCart();
                        System.out.println("\nCart Total: $" + String.format("%.2f", myCart.getCartTotal()));
                        System.out.println("\n--- Cart Menu ---");
                        System.out.println("1. Check Out");
                        System.out.println("2. Remove Product from the cart");
                        System.out.println("3. Back to the home screen");
                        System.out.println("Enter Command:");

                        cartInput = scanner.nextInt();
                        scanner.nextLine();

                        if (cartInput == 1) {
                            // CHECKOUT. Making the cart empty after checking out and sends user back to menu
                            if (myCart.cart.isEmpty()) {
                                System.out.println("Your cart is empty. Nothing to check out.");
                            } else {
                                System.out.println("\nProcessing payment of $" + String.format("%.2f", myCart.getCartTotal()) + "...");
                                System.out.println("Success! Thank you for your purchase.");
                                myCart.cart.clear();
                                inCart = false;
                            }

                        } else if (cartInput == 2) {
                            if (myCart.cart.isEmpty()) {
                                System.out.println("Cart is already empty.");
                            } else {
                                System.out.println("\nEnter the SKU of the product to remove:");
                                String skuToRemove = scanner.nextLine();

                                Product productToRemove = null;

                                // Search the cart for the matching SKU
                                for (Product p : myCart.cart) {
                                    if (p.getSku().equalsIgnoreCase(skuToRemove)) {
                                        productToRemove = p;
                                        break;
                                    }
                                }

                                if (productToRemove != null) {
                                    myCart.removeFromCart(productToRemove);
                                    System.out.println("\n" + productToRemove.getName() + " was removed from your cart.");
                                } else {
                                    System.out.println("\nSKU not found in your cart.");
                                }
                            }
                        } else if (cartInput == 3) {
                            System.out.println("Returning Home...");
                            inCart = false;
                        } else {
                            System.out.println("Invalid option. try again.");
                        }
                    }
                } else {
                    System.out.println("Returning Home...");
                }
            } else if (userInput == 3) {
                System.out.println("Thank you for shopping at out store!!");
                System.exit(0);
            } else {
                System.out.println("Invalid option. Please try again.");
            }

        }
    }
}