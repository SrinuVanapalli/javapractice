package Main.java.firstjavapractice.DSA.conditionalLoops;

import java.util.Scanner;

public class ElectricityBill {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Previous Meter Reading:");
                int previousReading = sc.nextInt();

                System.out.println("Enter Current Meter Reading:");
                int currentReading = sc.nextInt();

                if (currentReading < previousReading) {
                    System.out.println("Invalid Meter Readings");
                } else {

                    int units = currentReading - previousReading;
                    double energyCharges = 0;

                    if (units <= 100) {
                        energyCharges = units * 2;
                    }
                    else if (units <= 200) {
                        energyCharges = (100 * 2) + ((units - 100) * 3);
                    }
                    else if (units <= 300) {
                        energyCharges = (100 * 2) + (100 * 3)
                                + ((units - 200) * 5);
                    }
                    else {
                        energyCharges = (100 * 2) + (100 * 3)
                                + (100 * 5) + ((units - 300) * 7);
                    }

                    double fixedCharges = 100;
                    double meterCharges = 30;

                    double totalBill = energyCharges
                            + fixedCharges + meterCharges;

                    System.out.println("Electricity Units Consumed: " + units);
                    System.out.println("Energy Charges: Rs. " + energyCharges);
                    System.out.println("Fixed Charges: Rs. " + fixedCharges);
                    System.out.println("Meter Charges: Rs. " + meterCharges);
                    System.out.println("--------------------------------");
                    System.out.println("Total Electricity Bill: Rs. " + totalBill);
                }

                sc.close();
    }
}




