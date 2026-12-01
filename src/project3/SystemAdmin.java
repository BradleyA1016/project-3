package project3;

public class SystemAdmin extends CourseSection{
    public void addCourse(){
        System.out.println("Course has been added");
    }

    public void assignInstructor(FacultyMember instructor){
        System.out.println("Instructor has been assigned to this course");
    }
    public boolean enrollStudent(Student student){
        if(Student != true){ //Not working just implementing abstract methods
            System.out.println("Student has been enrolled to this course");
            return true;
        }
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
