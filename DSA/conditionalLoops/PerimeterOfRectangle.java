package Main.java.firstjavapractice.DSA.conditionalLoops;

import java.util.Scanner;

public class PerimeterOfRectangle {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length fo the rectangle");
        double length = sc.nextDouble();
        System.out.println("Enter the breadth of the rectangle");
        double breadth = sc.nextDouble();
        double perimeter = 2*(length + breadth);
        System.out.println("Perimeter of the rectangle is : "+ perimeter);
        sc.close();
    }
}
