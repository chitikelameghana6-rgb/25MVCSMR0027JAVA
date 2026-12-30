package labprograms.Experiment_2;

class Student {

    int rollNo;
    String name;
    int marks;

    // Constructor
    Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    // Display Method
    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("--------------------");
    }
}

// Driver Class
public class MemoryDemo {

    public static void main(String[] args) {

        // Creating multiple objects
        Student s1 = new Student(101, "Bhargavi", 95);
        Student s2 = new Student(102, "Meghana", 90);
        Student s3 = new Student(103, "Priya", 88);

        // Displaying object details
        System.out.println("STUDENT DETAILS");
        System.out.println("====================");

        s1.display();
        s2.display();
        s3.display();
    }
}
