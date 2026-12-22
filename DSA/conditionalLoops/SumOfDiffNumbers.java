/*Take integer inputs till the user enters 0 and print the sum of all numbers*/
package Main.java.firstjavapractice.DSA.conditionalLoops;

import java.util.Scanner;

public class SumOfDiffNumbers {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean flag = true;
        int sum = 0;
        while(flag) {
            System.out.println("Enter the number to add or 0 to exit : ");
            int n = sc.nextInt();
            sum = sum + n;
            if (n == 0) {
                System.out.println("Sum of the numbers : "+ sum);
                flag = false;
            }
        }
        sc.close();
    }
}
