package pdf1;

class Bca {
    String name;
    int rollNo;
    int marks;

    Bca(String name, int rollNo, int marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    String calculateGrade() {
        if (marks >= 90)
            return "A+";
        else if (marks >= 80)
            return "A";
        else if (marks >= 70)
            return "B";
        else if (marks >= 60)
            return "C";
        else if (marks >= 50)
            return "D";
        else
            return "F";
    }

    void displayGrade() {
        System.out.println(name + " (Roll: " + rollNo + ") - Marks: " + marks + " - Grade: " + calculateGrade());
    }
}

public class BcaDemo {
    public static void main(String[] args) {
        Bca s1 = new Bca("salbeen", 101, 85);
        Bca s2 = new Bca("riya", 102, 92);
        Bca s3 = new Bca("sarjak", 103, 65);
        Bca s4 = new Bca("sita", 104, 45);

        s1.displayGrade();
        s2.displayGrade();
        s3.displayGrade();
        s4.displayGrade();
    }
}
