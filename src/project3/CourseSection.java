package project3;

public abstract class CourseSection extends Course{
    public abstract void assignInstructor(FacultyMember instructor);
    public abstract boolean enrollStudent(Student student);
    public abstract boolean conflictsWith(CourseSection otherSection);
}
class Student {

}
class FacultyMember {

}
