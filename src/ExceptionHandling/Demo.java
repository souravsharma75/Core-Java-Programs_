package ExceptionHandling;

public class Demo {

//    Exception Propagation
    static void method1(){
        throw new ArithmeticException("Error in method1");
    }
    static void method2(){
        method1();
    }

    public static void main(String[] args) {
        try {
            method2();
        }catch (ArithmeticException e) {
            System.out.println("Caught in main: " +e.getMessage());
        }
        System.out.println("Programs continues..");
    }
}
