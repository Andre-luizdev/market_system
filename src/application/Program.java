package application;


import entities.Automatic_Generator;
import entities.Inventory;
import entities.Product;
import entities.Sections;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Product product = new Product();
        Sections sec = new Sections();
        Inventory inventory = new Inventory();
        Automatic_Generator autoGen = new Automatic_Generator();


        int op = 0;
        while (op != 4) {
            System.out.println();
            System.out.print("----- WELCOME TO MARKET SYSTEM -----");
            System.out.println();
            System.out.println(" 1 - ADD PRODUCT");
            System.out.println(" 2 - FIND PRODUCT");
            System.out.println(" 3 - EDIT PRODUCT");
            System.out.println(" 4 - CANCEL");
            System.out.println();
            System.out.print(" Option: ");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    Random random = new Random();
                    System.out.println("\n ----- ADDING NEW PORDUCT -----");
                    sc.nextLine();
                    System.out.print("Product name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double pc = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int qnt = sc.nextInt();
                    System.out.print("Section: ");
                    String type = sc.next();
                    sc.nextLine();

                    int id = autoGen.generateId();

                    product = new Product(name, pc, qnt, type, id);
                    inventory.addProduct(product);
                    product.setId(id);

                    System.out.print("Product added: " + product.getName());
                    System.out.println();
                    break;
                case 2:
                    System.out.println();
                    System.out.print("What is the name of the product: ");
                    String p = sc.next();
                    boolean encontrado = false;
                    Product find = inventory.findProductName(p);
                    System.out.print(product.toString());
                    System.out.println();

                case 3:
                    System.out.println();
                    System.out.println("\n ----- EDIT PRODUCT -----");
                    System.out.print("Enter Product ID to edit: ");
                    int searchId = sc.nextInt();
                    Product productToEdit = inventory.findPoductId(searchId);
                    if(productToEdit != null){
                        System.out.println("Product found: " + productToEdit.getName());
                        sc.nextLine();
                        System.out.println();
                        System.out.print("New Name: (or press Enter to keep current): ");
                        String newName = sc.nextLine();
                        if(!newName.isEmpty()) productToEdit.setName(newName);

                        System.out.print("New Price: ");
                        double newPrice = sc.nextDouble();
                    }
            }

        }


        System.out.println();
        sc.close();
    }
}


