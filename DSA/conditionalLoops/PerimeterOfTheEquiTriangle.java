package Main.java.firstjavapractice.DSA.conditionalLoops;

import java.util.Scanner;

public class PerimeterOfTheEquiTriangle {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of the equilateral trinagle");
        double side = sc.nextDouble();
        double perimeter = side * 3;
        System.out.println("Perimeter of the given equilateral triangle is "+ perimeter);
    }
}
