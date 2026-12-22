package Main.java.firstjavapractice.DSA.conditionalLoops;

import java.util.Scanner;

public class VolumeOfCone {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of the base circle : ");
        double radius = sc.nextDouble();
        System.out.println("Enter the height of the cone : ");
        double height = sc.nextDouble();
        double volume = (Math.PI * radius * radius * height)/3;
        System.out.println("Volume of the cone is : " + volume);
        sc.close();
    }
}
