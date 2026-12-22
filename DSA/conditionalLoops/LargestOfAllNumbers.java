/*Take integer inputs till the user enters 0 and print the largest number from all.*/
package Main.java.firstjavapractice.DSA.conditionalLoops;

import java.util.Scanner;

public class LargestOfAllNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int large = sc.nextInt();
        boolean flag = true;
        while( flag){
            System.out.println("Enter the next number ");
            int next = sc.nextInt();
            if(next == 0 ) {
                flag = false;
            }
            else {
                if (large < next) {
                    large = next;
                }
            }
        }
        System.out.println("Largest number is : " + large);
        sc.close();
    }
}
