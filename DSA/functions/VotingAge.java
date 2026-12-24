package Main.java.firstjavapractice.DSA.functions;

import java.util.Scanner;

public class VotingAge {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[]args){

        voterCheck();
    }
        static void voterCheck(){
            System.out.println("Enter the Age of the Voter : ");
            int age = sc.nextInt();
            if(age>=18){
                System.out.println("You are eligible to Vote");
            }else{
                System.out.println("You are Not eligible to vote");
            }
        }
}
