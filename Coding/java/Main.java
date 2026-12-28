import java.util.Scanner;

class Student {
    String name;
    int mark1, mark2, mark3;
    int total;
    double average;

    public Student() {
        System.out.println("Default constructor: ");
        this.name = "Unknown";
        this.mark1 = 0;
        this.mark2 = 0;
        this.mark3 = 0;
        calculate();
    }

    public Student(String name) {
        this(name, 0, 0, 0);
        System.out.println("Overloaded (1-arg) constructor:");
    }

    public Student(String name, int mark1, int mark2, int mark3) {
        System.out.println("Parameterized (4-arg) constructor:");
        this.name = name;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
        calculate();
    }

    public Student(Student other) {
        System.out.println("Copy constructor called");
        this.name = other.name;
        this.mark1 = other.mark1;
        this.mark2 = other.mark2;
        this.mark3 = other.mark3;
        calculate();
    }

    private Student(String name, int sameMark) {
        System.out.println("Private constructor called");
        this.name = name;
        this.mark1 = sameMark;
        this.mark2 = sameMark;
        this.mark3 = sameMark;
        calculate();
    }

    public static Student createWithSameMarks(String name, int sameMark) {
        return new Student(name, sameMark);
    }

    void getInput() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        name = sc.nextLine();

        System.out.print("Enter mark 1: ");
        mark1 = sc.nextInt();

        System.out.print("Enter mark 2: ");
        mark2 = sc.nextInt();

        System.out.print("Enter mark 3: ");
        mark3 = sc.nextInt();
    }

    void calculate() {
        total = mark1 + mark2 + mark3;
        average = total / 3.0;
    }

    void display() {
        System.out.println("--- Result ---");
        System.out.println("Name: " + name);
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();

        Student s2 = new Student("Priya");
        s2.display();

        Student s3 = new Student("Arun", 80, 90, 85);
        s3.display();

        Student s4 = new Student(s3);
        s4.display();

        Student s5 = Student.createWithSameMarks("Kiran", 75);
        s5.display();
    }
}
