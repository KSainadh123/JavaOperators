package Comparisionoperators;

public class Floatingpointcheck {
    public static void main(String[] args) {
        float a = 33.35f;
        float b = 25.5666f;

        float epsilonValue = 0.00023f;

        if (Math.abs(a - b) < epsilonValue) {

            System.out.println("Equal within tolerance");
        } else {
            System.out.println("Not equal");
        }
    }
}
