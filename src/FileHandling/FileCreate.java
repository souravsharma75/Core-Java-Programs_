package FileHandling;

import java.io.File;
import java.io.IOException;

public class FileCreate {

    public static void main(String[] args) {

        try {
            File f = new File("demo1.txt");
            if (f.createNewFile()) {
                System.out.println("File created: " +f.getName());
            } else {
                System.out.println("File already exists");
            }
        } catch (IOException e) {
            System.out.println("An error occurred");
            e.printStackTrace();
        }
    }
}
