class Student {
    int id;
    String name;
    double cgpa;

    // Constructor to initialize Student object
    Student(int id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }

    // Method to display student details
    void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name + " | CGPA: " + cgpa);
    }
}

public class StudentMain {
    public static void main(String[] args) {
        // Creating 3 objects of Student class
        Student s1 = new Student(101, "Rahim", 3.75);
        Student s2 = new Student(102, "Karim", 3.50);
        Student s3 = new Student(103, "Nusrat", 3.92);

        // Displaying details of all 3 students
        System.out.println("--- Student Details ---");
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
    }
}