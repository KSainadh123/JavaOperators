package Operators;

import java.util.Scanner;

public class Discontcaluculator {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter total bill: ");

            double bill = sc.nextDouble();
            bill = bill-bill * 0.10;
            System.out.println("Final bill after 10% discount: " + bill);
        }
    }

