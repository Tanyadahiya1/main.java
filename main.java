
import java.util.*;

abstract class Person {

    protected String name;
    protected String email;

    public Person() {
    }

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public abstract void displayInfo();
}

class Student extends Person {

    private int rollNo;
    private String course;
    private double marks;
    private String grade;

    public Student(int rollNo, String name, String email, String course) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
    }

    public Student(int rollNo, String name, String email, String course, double marks, String grade) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        this.grade = grade;
    }

    public int getRollNo() {
        return rollNo;
    }

    @Override
    public void displayInfo() {
        System.out.println("Student Info:");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
    }

    public void displayInfo(boolean showDetails) {
        System.out.println("[Note] Overloaded display method:");
        displayInfo();
        if (showDetails) {
            System.out.println("Marks: " + marks);
            System.out.println("Grade: " + grade);
        }
    }
}

interface RecordActions {

    void addStudent(Student s);

    void deleteStudent(int rollNo);

    void updateStudent(int rollNo, Student s);

    Student searchStudent(int rollNo);

    void viewAllStudents();
}

class StudentManager implements RecordActions {

    private Map<Integer, Student> studentMap = new HashMap<>();

    @Override
    public void addStudent(Student s) {
        if (studentMap.containsKey(s.getRollNo())) {
            System.out.println("Duplicate roll number! Cannot add student.");
        } else {
            studentMap.put(s.getRollNo(), s);
            System.out.println("Student added successfully!");
        }
    }

    @Override
    public void deleteStudent(int rollNo) {
        if (studentMap.remove(rollNo) != null) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    @Override
    public void updateStudent(int rollNo, Student s) {
        if (studentMap.containsKey(rollNo)) {
            studentMap.put(rollNo, s);
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    @Override
    public Student searchStudent(int rollNo) {
        return studentMap.get(rollNo);
    }

    @Override
    public void viewAllStudents() {
        for (Student s : studentMap.values()) {
            s.displayInfo();
            System.out.println("--------------------");
        }
    }
}

final class FinalDemo {

    public final void message() {
        System.out.println("This is a final method in a final class.");
    }

    @Override
    protected void finalize() {
        System.out.println("Finalize method called before object is garbage collected.");
    }
}

public class Main {

    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        Student s1 = new Student(101, "Ankit", "ankit@mail.com", "B.Tech");
        Student s2 = new Student(102, "Riya", "riya@mail.com", "M.Tech", 90.5, "A");

        manager.addStudent(s1);
        manager.addStudent(s2);

        System.out.println();

        s1.displayInfo();
        System.out.println();

        s2.displayInfo();
        System.out.println("Research Area: AI");
        System.out.println();

        s1.displayInfo(true);
        System.out.println();

        FinalDemo fd = new FinalDemo();
        fd.message();
        fd = null;
        System.gc();
    }
}
