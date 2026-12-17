// Module 6 — Home Practice Q2: Employee Payroll Management System
// CodeChef URL: https://www.codechef.com/practice/course/lld/LLDSOLIDTWO/problems/SOLIDTWO10
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Employee employee = new Employee("EMP101", "Rahul", 50000);
        SalaryCalculator salaryCalculator = new StandardSalaryCalculator();
        TaxCalculator taxCalculator = new StandardTaxCalculator();
        PayslipGenerator payslipGenerator = new PayslipGenerator();
        PayrollService payrollService = new PayrollService(payslipGenerator);
        payrollService.processPayroll(employee, salaryCalculator, taxCalculator);
    }
}

class Employee {
    private String employeeId;
    private String employeeName;
    private double baseSalary;

    public Employee(String employeeId, String employeeName, double baseSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.baseSalary = baseSalary;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
}

interface SalaryCalculator {
    double calculateSalary(double baseSalary);
}

class StandardSalaryCalculator implements SalaryCalculator {
    @Override
    public double calculateSalary(double baseSalary) {
        return baseSalary + 5000;
    }
}

interface TaxCalculator {
    double calculateTax(double salary);
}

class StandardTaxCalculator implements TaxCalculator {
    @Override
    public double calculateTax(double salary) {
        return salary * 0.10;
    }
}

class PayslipGenerator {
    public String generatePayslip(Employee employee, double finalSalary, double tax) {
        double netSalary = finalSalary - tax;
        return "Employee ID: " + employee.getEmployeeId()
                + "\nEmployee Name: " + employee.getEmployeeName()
                + "\nFinal Salary: " + finalSalary
                + "\nTax Deducted: " + tax
                + "\nNet Salary: " + netSalary;
    }
}

class PayrollService {
    private PayslipGenerator payslipGenerator;

    public PayrollService(PayslipGenerator payslipGenerator) {
        this.payslipGenerator = payslipGenerator;
    }

    public void processPayroll(Employee employee, SalaryCalculator salaryCalculator, TaxCalculator taxCalculator) {
        double finalSalary = salaryCalculator.calculateSalary(employee.getBaseSalary());
        double tax = taxCalculator.calculateTax(finalSalary);
        String payslip = payslipGenerator.generatePayslip(employee, finalSalary, tax);
        System.out.println(payslip);
    }
}
