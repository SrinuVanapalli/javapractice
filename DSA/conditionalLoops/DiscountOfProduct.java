package Main.java.firstjavapractice.DSA.conditionalLoops;


import java.util.Scanner;

public class DiscountOfProduct {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Product Price:");
        double price = sc.nextDouble();

        double discountPercentage;

        if (price >= 10000) {
            discountPercentage = 20;
        }
        else if (price >= 5000) {
            discountPercentage = 10;
        }
        else if (price >= 2000) {
            discountPercentage = 5;
        }
        else {
            discountPercentage = 0;
        }

        double discountAmount = (price * discountPercentage) / 100;

        double finalPrice = price - discountAmount;

        System.out.println("Original Price: Rs. " + price);
        System.out.println("Discount Percentage: " + discountPercentage + "%");
        System.out.println("Discount Amount: Rs. " + discountAmount);
        System.out.println("Final Price: Rs. " + finalPrice);

        sc.close();
    }
}

