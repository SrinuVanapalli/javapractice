package Main.java.firstjavapractice.DSA.functions.AddingNumbers;

import java.util.Scanner;

public class SumOfNnumbers {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = sc.nextInt();

        numbers(n);
    }
      static void numbers(int n){

          for (int i = 1; i<=n; i++){
            System.out.print(i);
            if(i<n){
                System.out.print(", ");
            }
        }

    }

}
