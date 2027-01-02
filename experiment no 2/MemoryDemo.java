class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class MemoryDemo {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Akshitha");
        Student s2 = new Student(102, "Navya");
        Student s3 = new Student(103, "Lavanya");

        System.out.println("Student 1:");
        s1.display();

        System.out.println("Student 2:");
        s2.display();

        System.out.println("Student 3:");
        s3.display();
    }
}