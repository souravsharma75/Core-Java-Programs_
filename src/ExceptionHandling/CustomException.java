package ExceptionHandling;

// Custom Checked Exception
class MyCheckedException extends Exception {
    MyCheckedException(String message) {
        super(message);
    }
}
// Custom Unchecked Exception
class MyUncheckedException extends RuntimeException {
    MyUncheckedException(String message) {
        super(message);
    }
}

public class CustomException {
//    Method that throws Checked Exception
    static void checkMethod() throws MyCheckedException {
        System.out.println("Inside Checked Method");
        throw new MyCheckedException("This is Checked Exception");
    }
//    Method that throws Unchecked Exception
    static void uncheckedMethod() {
        System.out.println("Inside Unchecked Method");
        throw new MyUncheckedException("This is Unchecked Exception");
    }

    public static void main(String[] args) {
//        Handle Checked Exception
        try {
            checkMethod();
        } catch (MyCheckedException e) {
            System.out.println("Caught Checked Exception: "+e.getMessage());
        }
        System.out.println("Checked Exception handled.. Program continues...\n");
//        Unchecked Exception (no try-catch needed (optional for the programmer to use try-catch))
//        uncheckedMethod();
//        System.out.println("This line not execute if Unchecked Exception is not caught");

        try {
            uncheckedMethod();
        } catch (MyUncheckedException e) {
            System.out.println("Caught Unchecked Exception: "+e.getMessage());
        }
        System.out.println("Unchecked also handled...");
    }
}