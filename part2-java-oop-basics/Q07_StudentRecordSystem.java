// Q7. Student Record System
public class Q07_StudentRecordSystem {

    static class Student {
        int rollNo;
        String name;
        String course;
        double fees;
        String email;

        // 2-arg constructor -> chains to 3-arg
        Student(int rollNo, String name) {
            this(rollNo, name, "General");
        }

        // 3-arg constructor -> chains to 4-arg
        Student(int rollNo, String name, String course) {
            this(rollNo, name, course, 50000.0);
        }

        // 4-arg constructor -> chains to 5-arg (all defaults converge in the 5-arg constructor)
        Student(int rollNo, String name, String course, double fees) {
            this(rollNo, name, course, fees, null);
        }

        // Master constructor (single place for defaults)
        Student(int rollNo, String name, String course, double fees, String email) {
            this.rollNo = rollNo;
            this.name = name;
            this.course = (course == null) ? "General" : course;
            this.fees = fees;
            this.email = (email == null)
                    ? name.toLowerCase().replace(" ", "") + rollNo + "@college.edu"
                    : email;
        }

        // Copy constructor
        Student(Student other) {
            this(other.rollNo, other.name, other.course, other.fees, other.email);
        }

        void display() {
            System.out.println("Roll: " + rollNo + " | Name: " + name
                    + " | Course: " + course + " | Fees: " + fees + " | Email: " + email);
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student(101, "Ananya");
        Student s2 = new Student(102, "Vikram", "CSE");
        Student s3 = new Student(103, "Meera", "ECE", 62000.0);
        Student s4 = new Student(104, "Rahul", "IT", 58000.0, "rahul.dev@gmail.com");
        Student s5 = new Student(s2); // copy of s2

        System.out.println("--- 5 Students ---");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        // Modify original s2 after copying
        s2.course = "AI & ML";
        s2.fees = 75000.0;
        s2.email = "vikram.updated@college.edu";

        System.out.println("\n--- After modifying s2 (original) ---");
        System.out.print("Original s2: ");
        s2.display();
        System.out.print("Copy s5:     ");
        s5.display();
    }
}
