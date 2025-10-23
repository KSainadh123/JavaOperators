package Logicaloperators;

import java.util.Scanner;

public class Divisioncheck23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();

        if (num % 2 == 0 && num % 3 == 0)// here we can use the and operation performs
            System.out.println("Divisible by both");
        else
            System.out.println("Not divisible by both");
    }
}
