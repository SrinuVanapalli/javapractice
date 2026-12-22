package Main.java.firstjavapractice.DSA.conditionalLoops;

import java.util.Scanner;

public class PerimeterOfParallelogram {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of the parallelogram");
        double side = sc.nextDouble();
        System.out.println("Enter the base of the parallelogram");
        double base = sc.nextDouble();
        double perimeter = 2*(side + base);
        System.out.println("Perimeter of the parallelogram is : "+ perimeter );
        sc.close();
    }
}
