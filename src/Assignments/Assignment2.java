package Assignments;

class Student {
    int id;
    String name;

    Student(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("----------------");
    }
}

public class Assignment2 {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Nandhu");
        Student s2 = new Student(102, "Akshay");
        Student s3 = new Student(103, "Rahul");

        s1.display();
        s2.display();
        s3.display();
    }
}
