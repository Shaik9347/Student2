public class Student {
    // Attributes
    String name;
    int age;
    String course;

    // Constructor
    public Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Method to display student details
    public void displayInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }

    // Main method
    public static void main(String[] args) {
        // Create a Student object
        Student s1 = new Student("Aarav", 20, "Computer Science");

        // Display the student's information
        s1.displayInfo();
    }
}

