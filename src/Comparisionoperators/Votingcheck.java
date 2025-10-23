package Comparisionoperators;

import java.util.Scanner;

public class Votingcheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        if (age >= 18)//here the condition 18 and above 18 are eligible for vote
            System.out.println("Eligible to vote.");
        else
            System.out.println("Not eligible.");
    }
}
