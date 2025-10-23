package Airthematicoperators;

public class Divisiblecheck {

    public static void main(String[] args) {
        int num=30;
        if (num % 5 == 0 && num % 3 == 0) {
            System.out.println("Divisible by both 5 and 3");
        } else {
            System.out.println("Not divisible by both");
        }
    }
}
