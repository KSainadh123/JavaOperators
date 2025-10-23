public class Test {
    public static void main (String []args){
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("hello");


        System.out.println(s1==s3);
         if(s1.equals(s3)) {
             System.out.println("strings are equall");
         }
         else{
             System.out.println("strings are not equall");

         }


        if (s1.equals(s2)) {
            System.out.println("Strings are equal.");
        } else {
            System.out.println("Strings are not equal.");
        }


    }
}




