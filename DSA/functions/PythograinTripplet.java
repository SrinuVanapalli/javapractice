package Main.java.firstjavapractice.DSA.functions;

import java.util.Scanner;

public class PythograinTripplet {
    public static void main(String[]args){
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter first number : ");
         int n1 = sc.nextInt();
         System.out.println("Enter second number : ");
         int n2 = sc.nextInt();
         System.out.println("Enter third number : ");
         int n3 = sc.nextInt();
         check(n1,n2,n3);
    }
    static void check(int n1,int n2,int n3){
        if(n1 <0 || n2 <0 || n3<0){
            System.out.println("Enter positive numbers");
        }else{
            int n1s = n1 * n1;
            int n2s = n2 * n2;
            int n3s = n3 * n3;
           boolean flag = false;
            if ((n1s + n2s) == n3s) {
               flag = true;
            }
            if ((n2s + n3s) == n1s) {
                flag = true;
            }
            if ((n3s + n1s) == n2s) {
                flag = true;
            }
            if(flag == true){
                System.out.println("Given numbers are Pythograin tripplets");
            }
            else{
                System.out.println("Given numbers are not Pythograin tripplets");
            }
        }
    }
}
