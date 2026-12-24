package Main.java.firstjavapractice.DSA.functions;

import java.util.Scanner;

public class LargestAmongThree {
   static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
       Large();
    }
    static void Large() {
        System.out.println("Enter frist number");
        int a = sc.nextInt();
        System.out.println("Enter second number");
        int b = sc.nextInt();
        System.out.println("Enter third number");
        int c = sc.nextInt();
        int largest ;
        if(a>=b && a>=c){
            largest = a;
        }else{
            if(b>=c){
                largest = b;
            }else{
                largest = c;
            }
        }
        System.out.println( largest);
        sc.close();
    }
}