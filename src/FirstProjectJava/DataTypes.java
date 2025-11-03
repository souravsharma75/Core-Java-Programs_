package FirstProjectJava;

import java.util.Scanner;

public class DataTypes {
    public static void main(String[] args) {
//        byte b = 127;
//        short s = 20000;
//        int i = 5000000;
//        long l = 1900000000L;
//        float f = 5.75f;
//        double d = 17.77d;
//        char c = 'A';
//        boolean bool = true;
//        String st ="Sourav";
//
//        System.out.println("byte: "+b);
//        System.out.println("short: "+s);
//        System.out.println("int: "+i);
//        System.out.println("long: "+l);
//        System.out.println("float: "+f);
//        System.out.println("double: "+d);
//        System.out.println("char: "+c);
//        System.out.println("boolean: "+bool);
//        System.out.println("string: "+st);


//        Scanner s = new Scanner(System.in);
//        System.out.println("Enter your firstName: ");
//        String st = s.next();     // Reads only one word(until a space, tab, or newline).It stops when it encounters a space.
//        System.out.println(st);
//        s.nextLine();
//
//        System.out.println("Enter your fullName: ");
//        String str = s.nextLine();    // Reads the entire line of text, including space
//        System.out.println(str);



        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age: ");
        int age = sc.nextInt();    // Reads integer, but leaves newline '\n' in buffer.

        sc.nextLine();      // add an extra nextLine() to clear the buffers. Consume leftover newline
//  nextInt(),next() or similar method followed by nextLine(),the nextLine() method skips input and reads an empty line
//  because nextInt() or similar methods don't consume leftover newline(\n) from the buffer
//  So add an extra nextLine() to clear the buffer before using nextLine().
        System.out.println("Enter name: ");
        String name = sc.nextLine();     // reads leftover newline, skips actual input

        System.out.println("Age: "+age+ " Name: "+name);
    }
}
