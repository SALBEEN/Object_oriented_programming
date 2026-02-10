package pdf1;

class SimpleEmployee {
    int id;
    double salary;

    // Constructor
    SimpleEmployee(int id, double salary) {
        this.id = id;
        this.salary = salary;
    }

    // Displaying employee details
    void display() {
        System.out.println("ID: " + id + ", Salary: " + salary);
    }
}

public class EmployeeHighestSalary {
    public static void main(String[] args) {
        int numOfEmp = 5;
        SimpleEmployee[] employees = new SimpleEmployee[numOfEmp];

        // Accept data for 5 employees
        employees[0] = new SimpleEmployee(101, 50000);
        employees[1] = new SimpleEmployee(102, 75000);
        employees[2] = new SimpleEmployee(103, 45000);
        employees[3] = new SimpleEmployee(104, 85000);
        employees[4] = new SimpleEmployee(105, 65000);

        SimpleEmployee highest = employees[0];
        for (int i = 1; i < employees.length; i++) {
            if (employees[i].salary > highest.salary) {
                highest = employees[i];
            }
        }

        System.out.println("Employee with highest salary:");
        highest.display();
    }
}
