package Logicaloperators;

public class Adminchecks {
    public static void main(String[] args) {
        boolean loggedIn = true;
        boolean isAdmin = true;
// admin and loggedin are same.so access granted.otherwise false means Access denined.
        if (loggedIn && isAdmin)
            System.out.println("Access Granted");
        else
            System.out.println("Access Denied");

    }
}
