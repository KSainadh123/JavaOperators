package Comparisionoperators;

import java.util.Scanner;

public class Stringcheck {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String a = sc.nextLine();
        System.out.print("Enter second string: ");
        String b = sc.nextLine();
        if (a.equals(b))//if(a==b)
            System.out.println("Equal");
        else
            System.out.println("Not Equal");

    }
}

