package FileHandling;

//import java.io.FileWriter;
//import java.io.IOException;
//
//public class TryWithResources {
//    public static void main(String[] args) {
//
//        try (FileWriter fw = new FileWriter("file.txt")) {
//            fw.write("Hello java with auto class");
//            System.out.println("File written successfully");
//        } catch (IOException e) {
//            System.out.println("Error: "+e.getMessage());
//        }
//    }
//}


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResources {         // try with resources automatically close the file
    public static void main(String[] args) {
//        try with resources with multiple resources(FileReader + BufferedReader)
        try (
            FileReader fr = new FileReader("Example.txt");
            BufferedReader br = new BufferedReader(fr);
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
        catch (IOException e) {
            System.out.println("Error: " +e.getMessage());
        }
    }
}