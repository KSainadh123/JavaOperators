package Operators;

public class swappinglogic {

    public static void main(String[] args) {
        int a = 5, b = 10;
//BY using third variable
        System.out.println("Before Swap: a=" + a + ", b=" + b);
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("After Swap: a=" + a + ", b=" + b);
        //without third variable
        // temp=a;
        //a=b;
        //b=temp;
    }

}
