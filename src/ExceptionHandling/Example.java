package ExceptionHandling;

import java.util.Scanner;

//class InvalidAgeException extends RuntimeException {
//    InvalidAgeException(String message) {
//        super(message);
//    }
//}
//
//public class Example {
//    public static void main(String[] args) {
//        Scanner s = new Scanner(System.in);
//        System.out.println("Enter your age: ");
//        int age = s.nextInt();
//
//        try {
//            if (age < 18) {
//                throw new InvalidAgeException("You are not eligible");
//            } else {
//                System.out.println("You can vote");
//            }
//        } catch (InvalidAgeException e) {
//            e.printStackTrace();
//        }
//    }
//}



class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}
public class Example {

    static void validAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        }
    }

    public static void main(String[] args) {
        try {
            validAge(20);
            System.out.println("Above 18 - Eligible");
        } catch (InvalidAgeException e) {
            System.out.println("Caught: " +e.getMessage());
        }
    }
}