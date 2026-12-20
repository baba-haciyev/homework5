package homework5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

//        System.out.println("Enter electronic products name: ");
//        String name = sc.nextLine();
//
//        System.out.println("Enter product code: ");
//        String code = sc.nextLine();
//
//        System.out.println("Enter product price: ");
//        double price = sc.nextDouble();
//        sc.nextLine();
//
//        System.out.println("Enter warranty years: ");
//        int warranty = sc.nextInt();
//        sc.nextLine();
//
//
//        Electronics laptop = new Electronics(name, code, price,  warranty);
//
//        System.out.println("===== ELECTRONICS DETAILS =====");
//        System.out.println("Product Name: " + laptop.getProductName());
//        System.out.println("Product Code: " + laptop.getProductCode());
//        System.out.println("Product Price: " + laptop.getPrice());
//        System.out.println("Warranty years: " + laptop.getWarranty() + " years");
//        double discount = laptop.calculateDiscount();
//        System.out.println("Discount: " + discount);
//        System.out.println("Final Price: " + (laptop.getPrice() - discount));

        System.out.println("Enter clothing product name");
        String productName = sc.nextLine();
        System.out.println("Enter clothing product code");
        String productCode = sc.nextLine();
        System.out.println("Enter clothing product price");
        double productPrice = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter size");
        String size = sc.nextLine();
        System.out.println("Enter material");
        String material = sc.nextLine();

        Clothing clothing = new Clothing(productName, productPrice,productCode, size, material);

        System.out.println("===== CLOTHING DETAILS =====");
        System.out.println("Product name: " + clothing.getProductName());
        System.out.println("Product price: " + clothing.getPrice());
        System.out.println("Product code: " + clothing.getProductCode());
        System.out.println("Product size: " + clothing.getSize());
        System.out.println("Product material: " + clothing.getMaterial());
        double discount = clothing.calculateDiscount();
        System.out.println("Discount- " + discount);
        System.out.println("Final price- " + (clothing.getPrice() - discount));

        System.out.println("Does product name contain 'Lap'?" + clothing.getProductName().contains("Lap"));
        System.out.println("Does product code start with 'PRD'?" + clothing.getProductCode().startsWith("PRD"));
        System.out.println("Product name length: " + clothing.getProductName().length());
        System.out.println("Is size equal to 'LARGE' "+ clothing.getSize().equalsIgnoreCase("LARGE"));



    }
}
