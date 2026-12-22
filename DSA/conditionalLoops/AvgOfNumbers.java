package Main.java.firstjavapractice.DSA.conditionalLoops;

import java.util.Scanner;

public class AvgOfNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter how many numbers you want:");
        int n = sc.nextInt();

        double sum = 0;

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter number " + i + ":");
            double num = sc.nextDouble();

            sum = sum + num;
        }

        double average = sum / n;

        System.out.println("Sum of numbers: " + sum);
        System.out.println("Average of numbers: " + average);

        sc.close();
    }
}
