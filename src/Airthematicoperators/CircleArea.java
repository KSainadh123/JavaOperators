package Airthematicoperators;

import java.util.Scanner;

public class CircleArea {
    public static void main(String[] args) {
//scanner to read the values
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();
        double area = 3.14159 * radius * radius;
        System.out.println("Area of Circle: " + area);

    }
}