package FileHandling;

import java.io.*;

public class FHProject {
//    Log method using PrintWriter
    public static void log(String message) {
        try(PrintWriter pw = new PrintWriter(new FileWriter("log.txt",true))) {
            pw.println(message);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

//      Using BufferedWriter instead of PrintWriter
//    public static void log(String message) {
//        try(BufferedWriter bw = new BufferedWriter(new FileWriter("log.txt",true))) {
//            bw.write(message);
//            bw.newLine();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }

//    Create file if it does not exist
    public static void createFile(String fileName) {
        File f = new File(fileName);
        try {
            if (f.exists()) {
                log("File already exists: "+fileName);
            } else {
                f.createNewFile();
                log("File created successfully: "+fileName);
            }
        } catch (IOException e) {
            log("Error creating file: "+e.getMessage());
        }
    }
//    Write data to file
    public static void writeToFile(String fileName, String content) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            bw.write(content);
            bw.newLine();
            log("Data written to file: "+fileName);
        } catch (IOException e) {
            log("Error writing to file: "+e.getMessage());
        }
    }
//    Read data from file
    public static void readFromFile(String fileName) {
        try(BufferedReader r = new BufferedReader(new FileReader(fileName))) {
            log("Reading file from data: "+fileName);
            String line;
            System.out.println("File Content:");
            while ((line = r.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            log("Error reading file: "+e.getMessage());
        }
    }
//    Main Method
    public static void main(String[] args) {
        String fileName = "data123.txt";
        String data = "Hello Sourav!\nThis is a demo of Java File Handling Project.";

        log("-----Program Started-----");
        createFile(fileName);
        writeToFile(fileName,data);
        readFromFile(fileName);
        log("-----Program Ended-----");
        System.out.println("\nFile handling operations completed. Check data123.txt and log.txt.");
    }
}