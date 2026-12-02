package project3;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.io.FileNotFoundException;
public class SystemAdmin extends CourseSection{
    FileWriter Course;

    {
        try {
            Course = new FileWriter("Courses.txt");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void  createCourse(String CourseName, int CourseNumber){
        setCourseName(CourseName);
        setCourseNumber(CourseNumber);
        try {
            Course.write("Course Name: " + getCourseName());
            Course.write(System.lineSeparator());
            Course.write("Course Number: " + getCourseNumber());
            Course.close();
        }
        catch(IOException e){
            System.out.println("An error has occurred please try again later.");
        }


        System.out.println("New " + getCourseName() + " course created.");

    }

    public void assignInstructor(FacultyMember instructor){
        System.out.println("Instructor has been assigned to this course");
    }

    public boolean enrollStudent(Student student){
        /*
        if(Student != true){ //Not working just implementing abstract methods
            System.out.println("Student has been enrolled to this course");
            return true;
        }

         */
        return false;

    }
    //Doesn't function just implementing abstract methods
    public boolean conflictsWith(CourseSection otherSection){
        if(otherSection == this){
            System.out.println("This section conflicts with another section");
            return true;
        }
        return false;
    }

}
