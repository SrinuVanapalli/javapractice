package Main.java.firstjavapractice.DSA.conditionalLoops;

import java.util.Scanner;

public class DifferenceSumAndProductOfNumber {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        int org = n;
        int sum = 0;
        int product = 1;
          while(n>0){
              int temp  = n%10;
              sum = sum + temp;
              n = n/10;
          }
          System.out.println("sum of the digits of the number is : " + sum );

          while(org>0){
              int temp = org%10;
              product = product * temp;
              org = org /10;
          }
          System.out.println("Product of the numbers is : " + product );

          int difference = product - sum;

          System.out.println("Difference between the product and sum of the digits is : "+ difference );
          sc.close();

    }

}
