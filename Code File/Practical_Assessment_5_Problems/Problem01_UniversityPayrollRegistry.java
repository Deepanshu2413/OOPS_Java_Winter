import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Practical Problem 1: Smart University Payroll & Employee Registry System
 * Modules Covered: 1, 2, 3 (Fundamentals, OOP Pillars, Object Internals & Immutability)
 */
public class Problem01_UniversityPayrollRegistry {

    // Immutable Value Object: final class, private final fields, defensive copy, no setters
    public static final class SalarySlip {
        private final String empId;
        private final String employeeName;
        private final double netPay;
        private final LocalDate issuedDate;
        private final double[] deductions;

        public SalarySlip(String empId, String employeeName, double netPay, LocalDate issuedDate, double[] deductions) {
            this.empId = Objects.requireNonNull(empId);
            this.employeeName = Objects.requireNonNull(employeeName);
            this.netPay = netPay;
            this.issuedDate = Objects.requireNonNull(issuedDate);
            this.deductions = deductions == null ? new double[0] : Arrays.copyOf(deductions, deductions.length);
        }

        public String getEmpId() { return empId; }
        public String getEmployeeName() { return employeeName; }
        public double getNetPay() { return netPay; }
        public LocalDate getIssuedDate() { return issuedDate; }
        public double[] getDeductions() { return Arrays.copyOf(deductions, deductions.length); }

        @Override
        public String toString() {
            return String.format("SalarySlip[id=%s, name=%s, netPay=%.2f, date=%s, deductions=%s]",
                    empId, employeeName, netPay, issuedDate, Arrays.toString(deductions));
        }
    }

    // Abstract Base Class with Encapsulation, static counter, constructor chaining, equals/hashCode
    public static abstract class Employee {
        private static int idCounter = 1000;

        private final String empId;
        private final String name;
        protected final double basePay;

        protected Employee(String name, double basePay) {
            this("EMP-" + (++idCounter), name, basePay);
        }

        protected Employee(String empId, String name, double basePay) {
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be blank");
            if (basePay < 0) throw new IllegalArgumentException("Base pay cannot be negative");
            this.empId = empId.trim();
            this.name = name.trim();
            this.basePay = basePay;
        }

        public String getEmpId() { return empId; }
        public String getName() { return name; }

        public abstract double calculateNetPay();
        public abstract SalarySlip issueSalarySlip(LocalDate date);

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Employee other)) return false;
            return empId.equals(other.empId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(empId);
        }
    }

    public static class FullTimeEmployee extends Employee {
        private final double hraPercent;

        public FullTimeEmployee(String name, double baseSalary) {
            this(name, baseSalary, 0.20);
        }

        public FullTimeEmployee(String empId, String name, double baseSalary, double hraPercent) {
            super(empId, name, baseSalary);
            this.hraPercent = hraPercent;
        }

        public FullTimeEmployee(String name, double baseSalary, double hraPercent) {
            super(name, baseSalary);
            this.hraPercent = hraPercent;
        }

        @Override
        public double calculateNetPay() {
            double gross = basePay + (basePay * hraPercent);
            double taxRate = (gross > 65000) ? 0.12 : 0.08;
            return gross - (gross * taxRate);
        }

        @Override
        public SalarySlip issueSalarySlip(LocalDate date) {
            double gross = basePay + (basePay * hraPercent);
            double taxRate = (gross > 65000) ? 0.12 : 0.08;
            double tax = gross * taxRate;
            return new SalarySlip(getEmpId(), getName(), gross - tax, date, new double[]{tax});
        }
    }

    public static class ContractEmployee extends Employee {
        private final int hoursWorked;
        private final int overtimeHours;

        public ContractEmployee(String name, double hourlyRate, int hoursWorked) {
            super(name, hourlyRate);
            this.hoursWorked = Math.max(0, hoursWorked);
            this.overtimeHours = Math.max(0, hoursWorked - 100);
        }

        @Override
        public double calculateNetPay() {
            double regular = Math.min(hoursWorked, 100) * basePay;
            double overtime = overtimeHours * (basePay * 1.5);
            double pfDeduction = 500.0;
            return regular + overtime - pfDeduction;
        }

        @Override
        public SalarySlip issueSalarySlip(LocalDate date) {
            return new SalarySlip(getEmpId(), getName(), calculateNetPay(), date, new double[]{500.0});
        }
    }

    public static void main(String[] args) {
        FullTimeEmployee emp1 = new FullTimeEmployee("Asha Verma", 60000.0, 0.20);
        ContractEmployee emp2 = new ContractEmployee("Rohan Mehta", 500.0, 120);
        FullTimeEmployee duplicateIdEmp = new FullTimeEmployee(emp1.getEmpId(), "Asha Duplicate", 55000.0, 0.15);

        Set<Employee> registry = new HashSet<>();
        registry.add(emp1);
        registry.add(emp2);
        boolean addedDup = registry.add(duplicateIdEmp);

        LocalDate today = LocalDate.of(2026, 12, 12);
        SalarySlip slip1 = emp1.issueSalarySlip(today);
        double[] leaked = slip1.getDeductions();
        leaked[0] = 0.0; // Mutate returned defensive copy; original slip must stay unchanged

        StringBuilder report = new StringBuilder("=== UNIVERSITY PAYROLL REPORT ===\n");
        for (Employee e : new Employee[]{emp1, emp2}) {
            SalarySlip slip = e.issueSalarySlip(today);
            report.append(String.format("%-10s | %-14s | Net: %8.2f | %s%n",
                    e.getEmpId(), e.getName(), e.calculateNetPay(), slip));
        }
        report.append("Unique Registry Size: ").append(registry.size())
              .append(" | Duplicate Added: ").append(addedDup).append("\n")
              .append("Defensive Copy Intact: ").append(slip1.getDeductions()[0] > 0);

        System.out.println(report);

        // Self-assertions
        assert registry.size() == 2 : "Duplicate ID should be rejected by HashSet";
        assert !addedDup : "Duplicate ID must not be added";
        assert Math.abs(emp1.calculateNetPay() - 63360.0) < 0.01;
        assert Math.abs(emp2.calculateNetPay() - 64500.0) < 0.01;
        assert slip1.getDeductions()[0] > 0 : "Immutability broken!";
        System.out.println("ALL ASSERTIONS PASSED.");
    }
}
