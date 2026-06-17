class Employee {
    int empId;
    String name;
    double salary;

    Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }
}

class Demo {
    void display(Employee e) {
        System.out.println("Employee ID: " + e.empId);
        System.out.println("Employee Name: " + e.name);
        System.out.println("Salary: " + e.salary);
    }
}

public class Employeepara {
    public static void main(String[] args) {
        Employee e1 = new Employee(1, "Arjun", 50000);

        Demo d = new Demo();
        d.display(e1);
    }
}

