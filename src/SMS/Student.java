package SMS;

import java.util.Scanner;

public class Student {
    String name;
    int rollNumber;
    String className;
    String schoolName;

    Student(String name,int rollNumber,String className,String schoolName){
        this.name= name;
        this.rollNumber=rollNumber;
        this.className=className;
        this.schoolName=schoolName;
    }
    void display(){
        System.out.println("Name:"+name+"\nRoll No:"+rollNumber+"\nClass:"+className+"\nSchool:"+schoolName);
    }
}
class TestStudent{
    public static void main(String[] args) {
        Student s1 = new Student("Arjun",101,"12th","NPS Shimla");
        Student s2 = new Student("Rajan",102,"12th","NPS Shimla");
        s1.display();
        System.out.println();
        s2.display();
    }
}