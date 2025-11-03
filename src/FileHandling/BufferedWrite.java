package FileHandling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWrite {
    public static void main(String[] args) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("Example.txt"))) {
            bw.write("Hello, BufferedWriter is more efficient");
            bw.newLine();
            bw.write("Second line");
            System.out.println("Successfully written");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
