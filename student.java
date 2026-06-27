import java.util.ArrayList;

public class Student {

    private String name;
    private String grade;
    private ArrayList<String> courses;

    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
        this.courses = new ArrayList<>();
    }

    public void addCourse(String course) {
        courses.add(course);
        System.out.println(course + " added.");
    }

    public void removeCourse(String course) {
        if (courses.remove(course)) {
            System.out.println(course + " removed.");
        } else {
            System.out.println(course + " not found.");
        }
    }

    public void displayStudentInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Grade: " + grade);
        System.out.println("Courses: " + courses);
    }

    public static void main(String[] args) {
        Student s = new Student("Ramyah", "A");

        s.addCourse("Math");
        s.addCourse("English");
        s.displayStudentInfo();

        s.removeCourse("Math");
        s.displayStudentInfo();
    }
}
