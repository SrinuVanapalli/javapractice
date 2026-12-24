package Main.java.firstjavapractice.DSA.functions;

import java.util.Scanner;

public class EvenOrOdd {
    static Scanner sc = new Scanner(System.in);
    public static void main(String [] args){

        check();
    }
     static void check(){
        System.out.println("Enter a number : ");
        int num = sc.nextInt();
        if(num%2==0){
            System.out.println("Number is Even ");
        }else{
            System.out.println("Number is Odd");
        }
     }
}
