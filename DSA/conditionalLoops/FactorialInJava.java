package Main.java.firstjavapractice.DSA.conditionalLoops;

import java.util.Scanner;

public class FactorialInJava {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number ");
        int n = sc.nextInt();
        int fact = 1;
        if( n<0){
            System.out.println("Enter positive interger");
        }else{
        for (int i = 1; i<=n; i++){

          fact *= i;
        }
        System.out.println("Factorial of the number is "+ fact);
    }
    }
}
