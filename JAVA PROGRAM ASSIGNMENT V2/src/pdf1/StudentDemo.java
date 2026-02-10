package pdf1;

class Student {
    String name;
    int rollNo;
    double percentage;

    Student() {
        name = "Unknown";
        rollNo = 0;
        percentage = 0.0;
        System.out.println("Default constructor");
    }

    Student(String name, int rollNo, double percentage) {
        this.name = name;
        this.rollNo = rollNo;
        this.percentage = percentage;
        System.out.println("Parameterized constructor");
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("-------------------");
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();

        Student s2 = new Student("SALBEEN", 202, 92.5);
        s2.display();
    }
}
