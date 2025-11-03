package ExceptionHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class ExceptionDemo {
    public static void main(String[] args) {
        try {
            int a = 50, b = 0, c;
            c = a / b;
            System.out.println(c);
        } catch (ArithmeticException e) {
            System.out.println("Error " +e);
        }
        System.out.println("Program continues..");
    }



//    public static void main(String[] args) {
//        System.out.println("Program started...");
//
// //        Checked Exception Example
//        try {
//            FileReader fr =new FileReader("abc.txt");
//            System.out.println("File opened successfully");
//        } catch (FileNotFoundException e) {
//            System.out.println("Checked Exception occur at runtime: " +e);
//        }
// //        Unchecked Exception Example
//        try {
//            int a = 10/0;
//        } catch (ArithmeticException e) {
//            System.out.println("Unchecked Exception occur at runtime: " +e);
//        }
//        System.out.println("Program ended...");
//    }
}