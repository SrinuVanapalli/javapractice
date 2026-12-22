package Main.java.firstjavapractice.DSA.conditionalLoops;

import java.util.Scanner;

public class FibinoSeries {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int first = 0;
        int second = 1;
        System.out.print(first + " ," + second);
        System.out.println("Enter the Nth number of the series : ");
        int n = sc.nextInt();
        for(int i = 0; i <= n-2; ++i) {
            int third = first + second;
            first = second;
            second = third;
            System.out.print(" ," + third);
        }
        sc.close();
    }
}
