package OOPs;

// This is a simple Java program that demonstrates the use of classes and objects in Object-Oriented Programming (OOP). The program defines a `Student` class with attributes such as `name`, `course`, `rollNo`, and `college`. It also includes methods to mark attendance and print student details. In the `main` method, an instance of the `Student` class is created, and its attributes are set before calling the methods to mark attendance and print the details.
public class object {
    public static void main(String[] args) {
        // Student s1 = new Student();
        // s1.name = "Satya";
        // s1.rollNo = 121;
        // s1.course = "Btech";
        // s1.college = "NIU";

        // s1.markAttedance();
        // s1.print();

        Student s2 = new Student("Satya", "MCA", 567, "Aisect");
        s2.markAttedance();
        s2.print();
    }

}

class Student {
    String name;
    String course;
    int rollNo;
    String college;

    // default Constructor
    Student() {
    }

    // Parametrized constructor
    Student(String n, String c, int rn, String cl){
        name = n;
        course = c;
        rollNo = rn;
        college = cl;
    }

    void markAttedance() {
        System.out.println("Attandace Marked" + name);
    }

    void print() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Course: " + course);
        System.out.println("College: " + college);
    }

}



