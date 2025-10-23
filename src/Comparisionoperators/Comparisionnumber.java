package Comparisionoperators;

import java.util.Scanner;

public class Comparisionnumber {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter two numbers: ");
            int a = sc.nextInt();
            int b = sc.nextInt();
            if (a == b)
                System.out.println("Equal");
            else if (a > b)
                System.out.println("First is greater");
            else
                System.out.println("Second is greater");
        }

}
