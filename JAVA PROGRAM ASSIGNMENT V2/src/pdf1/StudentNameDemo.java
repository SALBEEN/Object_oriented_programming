package pdf1;

class StudentName {
    String firstName;
    String lastName;

    StudentName() {
        this.firstName = "";
        this.lastName = "";
    }

    StudentName(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String toString() {
        return firstName + " " + lastName;
    }
}

public class StudentNameDemo {
    public static void main(String[] args) {
        StudentName s1 = new StudentName("salbeen", "chapagain");
        StudentName s2 = new StudentName("sameeksha", "poudel");

        System.out.println("Student 1: " + s1);
        System.out.println("Student 2: " + s2);

        System.out.println("Using toString(): " + s1.toString());
    }
}
