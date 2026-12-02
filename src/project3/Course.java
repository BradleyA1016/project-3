package project3;

public abstract class Course extends Classroom{
    private String CourseName;
    private int CourseNumber;

    void setCourseName(String CourseName){
        if("" == CourseName){
            System.out.println("Invalid must input a course name.");
        }
        else{
            this.CourseName = CourseName;
        }

    }

    void setCourseNumber(int CourseNumber){
        if(CourseNumber < 0){
            System.out.println("Invalid Course Number must be greater than zero.");
        }
        else{
            this.CourseNumber = CourseNumber;
        }
    }

    String getCourseName(){
        return CourseName;
    }

    int getCourseNumber(){
        return CourseNumber;
    }
}
