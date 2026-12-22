package Main.java.firstjavapractice.DSA.conditionalLoops;


import java.util.Scanner;

public class LCM {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Number:");
        int num1 = sc.nextInt();

        System.out.println("Enter Second Number:");
        int num2 = sc.nextInt();

        if (num1 <= 0 || num2 <= 0) {
            System.out.println("Please enter positive numbers.");
        } else {

            int lcm = Math.max(num1, num2);

            while (true) {

                if (lcm % num1 == 0 && lcm % num2 == 0) {
                    break;
                }

                lcm++;
            }

            System.out.println("LCM of " + num1 + " and " + num2 + " is: " + lcm);
        }

        sc.close();
    }
}
