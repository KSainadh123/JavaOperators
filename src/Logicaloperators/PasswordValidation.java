package Logicaloperators;

import java.util.Scanner;

public class PasswordValidation {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Ask user to enter a password
        System.out.print("Enter a password: ");
        String password = sc.nextLine();

        // Condition 1: length greater than 8
        boolean lengthCheck = password.length() > 8;

        // Condition 2: contains at least one digit
        boolean containsDigit = false;
        for (int i = 0; i < password.length(); i++) {
            if (Character.isDigit(password.charAt(i))) {
                containsDigit = true;
                break;
            }
        }

        // Check if password satisfies at least one condition
        if (lengthCheck || containsDigit) {
            System.out.println("Password is acceptable (meets at least one condition).");
        } else {
            System.out.println("Password is not acceptable (does not meet any condition).");
        }

        // Close the Scanner
        sc.close();

    }

}