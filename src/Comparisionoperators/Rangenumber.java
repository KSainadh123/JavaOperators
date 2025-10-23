package Comparisionoperators;

import java.util.Scanner;

public class Rangenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        if (num >= 10 && num <= 50)
            System.out.println("Within range");
        else
            System.out.println("Out of range");
    }
}
