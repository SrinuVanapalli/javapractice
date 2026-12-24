package Main.java.firstjavapractice.DSA.functions.AddingNumbers;

import java.util.Scanner;

public class SumAndProduct {
    static Scanner sc = new Scanner(System.in);

     public static void main(String[]args){
         System.out.println("Enter number 1 : ");
         int  a = sc.nextInt();
         System.out.println("Enter number 2 : ");
         int b = sc.nextInt();
         int result = add(a,b);
         System.out.println("Sum of the numbers is : "+ result);
         int productAns = product(a,b);
         System.out.println("Product of the numbers is : "+ productAns);
     }
      static int add(int a, int b){
         int sum =a+b;
         return sum ;
     }
      static int product(int a, int b){
         int ans = a*b;
         return ans;
     }
}
