package Main.java.firstjavapractice.DSA.functions;

import java.util.Scanner;

public class PrimeNumbersBtwTwoNumbers {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number above 1 : ");
        int n1 = sc.nextInt();
        System.out.println("Enter second number : ");
        int n2 = sc.nextInt();
        prime(n1,n2);
    }
    static void prime(int n1,int n2){

        for(int i = n1; i<n2; i++){
            boolean flag = true;
            for(int j = 2; j<i; j++){
                if(i%j==0){
                    flag = false;
                    break;
                    }
            }
            if(flag==true){
                System.out.print(i + ", ");
            }
        }
    }
}
