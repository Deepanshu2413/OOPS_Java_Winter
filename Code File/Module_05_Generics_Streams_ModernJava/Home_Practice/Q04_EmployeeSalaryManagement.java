// Module 5 — Home Practice Q4: Employee Salary Management System
// CodeChef URL: https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND06
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

class Codechef {
    public static void main(String[] args) {
        FullTimeEmployee fullTimeEmployee = new FullTimeEmployee("E101", "Aman", 40000.0, 5000.0);
        SalesEmployee salesEmployee = new SalesEmployee("E102", "Sara", 30000.0, 100000.0, 0.05);

        System.out.println("Full-Time Employee: " + fullTimeEmployee.getName());
        System.out.println("Employee ID: " + fullTimeEmployee.getEmployeeId());
        System.out.println("Base Salary: " + fullTimeEmployee.getBaseSalary());
        System.out.println("Bonus: " + fullTimeEmployee.getBonus());
        System.out.println("Total Salary: " + fullTimeEmployee.calculateSalary());

        System.out.println();

        System.out.println("Sales Employee: " + salesEmployee.getName());
        System.out.println("Employee ID: " + salesEmployee.getEmployeeId());
        System.out.println("Base Salary: " + salesEmployee.getBaseSalary());
        System.out.println("Sales Commission: " + salesEmployee.calculateCommission());
        System.out.println("Total Salary: " + salesEmployee.calculateSalary());
    }
}

class Employee {
    private String employeeId;
    private String name;
    private double baseSalary;

    public Employee(String employeeId, String name, double baseSalary) {
        if (employeeId == null || employeeId.isBlank()) {
            throw new IllegalArgumentException("Invalid employee ID");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid employee name");
        }
        if (!Double.isFinite(baseSalary) || baseSalary < 0) {
            throw new IllegalArgumentException("Invalid base salary");
        }
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }
}

class FullTimeEmployee extends Employee {
    private double bonus;

    public FullTimeEmployee(String employeeId, String name, double baseSalary, double bonus) {
        super(employeeId, name, baseSalary);
        if (!Double.isFinite(bonus) || bonus < 0) {
            throw new IllegalArgumentException("Invalid bonus");
        }
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}

class SalesEmployee extends Employee {
    private double salesAmount;
    private double commissionRate;

    public SalesEmployee(String employeeId, String name, double baseSalary, double salesAmount, double commissionRate) {
        super(employeeId, name, baseSalary);
        if (!Double.isFinite(salesAmount) || salesAmount < 0) {
            throw new IllegalArgumentException("Invalid sales amount");
        }
        if (!Double.isFinite(commissionRate) || commissionRate < 0 || commissionRate > 1) {
            throw new IllegalArgumentException("Invalid commission rate");
        }
        this.salesAmount = salesAmount;
        this.commissionRate = commissionRate;
    }

    public double getSalesAmount() {
        return salesAmount;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public double calculateCommission() {
        return salesAmount * commissionRate;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + calculateCommission();
    }
}
