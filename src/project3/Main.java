package project3;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.io.FileNotFoundException;
public class Main {
    public static void main(String[] args) {
        System.out.println("Semester Class Scheduling and Course Management System starter application");
        System.out.println("Implement the project workflow here.");

        SystemAdmin Physics = new SystemAdmin();
        Physics.createCourse("Physics", 37645);
    }
}
