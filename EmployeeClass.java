class Employee {
    int id;
    String name;
    double salary;

    Employee() {
        this(101);
    }

    Employee(int id) {
        this(id, "John");
    }

    Employee(int id, String name) {
        this(id, name, 30000);
    }

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
    }
}

public class EmployeeClass {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.display();
    }
}
