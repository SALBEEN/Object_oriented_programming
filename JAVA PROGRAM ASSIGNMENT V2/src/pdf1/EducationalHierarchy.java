package pdf1;

class Employee {
    protected int empno;
    protected String empname;
    protected double salary;

    public Employee(int empno, String empname, double salary) {
        this.empno = empno;
        this.empname = empname;
        this.salary = salary;
    }

    public void getvalue() {
        System.out.println("Emp No: " + empno + ", Name: " + empname + ", Salary: " + salary);
    }
}

class Teaching extends Employee {
    private String designation;

    public Teaching(int empno, String empname, double salary, String designation) {
        super(empno, empname, salary);
        this.designation = designation;
    }

    public void setvalue() {
        super.getvalue();
        System.out.println("Designation: " + designation);
    }
}

class Office extends Employee {
    private String designation;

    public Office(int empno, String empname, double salary, String designation) {
        super(empno, empname, salary);
        this.designation = designation;
    }

    public void setvalue() {
        super.getvalue();
        System.out.println("Designation: " + designation);
    }
}

public class EducationalHierarchy {
    public static void main(String[] args) {
        Teaching teacher = new Teaching(101, "John Doe", 50000.0, "Professor");
        Office staff = new Office(201, "Jane Smith", 30000.0, "Clerk");

        System.out.print("Teaching Staff: ");
        teacher.setvalue();

        System.out.print("Office Staff: ");
        staff.setvalue();
    }
}
