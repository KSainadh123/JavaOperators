package Logicaloperators;

import java.util.Scanner;

public class PositiveorEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        boolean isPositive = num > 0;
        boolean isEven = num % 2 == 0;

        if (num == 0) {
            System.out.println("The number is zero. It is even but not positive or negative.");
        } else if (isPositive ^ isEven) {
            System.out.println("The number is either positive or even, but NOT both.");
        } else {
            System.out.println("The number is both positive and even OR neither.");
        }

        sc.close(); // Always good to close Scanner when done
    }
}
