// Module 2 — Class Lab Q2: Worked Example - Employee and Manager Salary
// CodeChef URL: https://www.codechef.com/learn/course/oops-java/BBSNBZ/problems/ZVKUSK18
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

class Codechef {
    public static void main(String[] args) {
        Employee base = new Employee(50000);
        Manager mgr = new Manager(80000);
        Employee polyRef = mgr;

        System.out.println("Employee Salary: " + base.getSalary());
        System.out.println("Manager Salary: " + mgr.getSalary());
        System.out.println("Parent-Typed Field Lookup: " + polyRef.salary);
        System.out.println("Parent-Typed Method Dispatch: " + polyRef.getSalary());
    }
}

class Employee {
    int salary;

    public Employee(int salary) {
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }
}

class Manager extends Employee {
    int salary;

    public Manager(int salary) {
        super(50000);
        this.salary = salary;
    }

    @Override
    public int getSalary() {
        return salary;
    }
}
