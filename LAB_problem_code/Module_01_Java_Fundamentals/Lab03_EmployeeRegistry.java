public class Lab03_EmployeeRegistry {

    static class Employee {
        private static int counter = 0;
        private static final String COMPANY_PREFIX;

        static {
            COMPANY_PREFIX = "TECH";
            System.out.println("[Static Block] Initialized registry with prefix: " + COMPANY_PREFIX);
        }

        private final String empId;
        private String name;
        private String department;
        private double baseSalary;

        public Employee() {
            this("Unassigned", "General", 30000.0);
        }

        public Employee(String name) {
            this(name, "Engineering", 50000.0);
        }

        public Employee(String name, String department, double baseSalary) {
            if (baseSalary < 0) {
                throw new IllegalArgumentException("Salary cannot be negative");
            }
            counter++;
            this.empId = COMPANY_PREFIX + "-" + (100 + counter);
            this.name = name;
            this.department = department;
            this.baseSalary = baseSalary;
        }

        public double calculateTotalPay(double... bonuses) {
            double total = baseSalary;
            for (double b : bonuses) {
                total += b;
            }
            return total;
        }

        public String getEmpId() { return empId; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getDepartment() { return department; }
        public double getBaseSalary() { return baseSalary; }

        public static int getTotalEmployees() {
            return counter;
        }

        public void displayInfo() {
            System.out.printf("%s | %-12s | Dept: %-12s | Base: %.2f%n",
                    empId, name, department, baseSalary);
        }
    }

    static void renameAndTryReassign(Employee e) {
        e.setName("Asha Verma"); // mutates caller's object
        e = new Employee("Shadow", "Temp", 10000); // reassigns local copy only
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee("Asha");
        Employee e3 = new Employee("Rohan", "Platform", 85000.0);

        System.out.println("\n=== Employee Registry ===");
        e1.displayInfo();
        e2.displayInfo();
        e3.displayInfo();

        System.out.printf("%n%s total pay (0 bonuses)    : %.2f%n", e1.getName(), e1.calculateTotalPay());
        System.out.printf("%s total pay (2 bonuses)    : %.2f%n", e3.getName(), e3.calculateTotalPay(5000, 7500));
        System.out.println("Total registered employees   : " + Employee.getTotalEmployees());

        // Pass-by-value object reference test
        renameAndTryReassign(e2);
        System.out.println("After renameAndTryReassign(e2): " + e2.getEmpId() + " -> " + e2.getName());

        // Object lifecycle / GC eligibility demonstration
        Employee temp = new Employee("Temp Contractor", "QA", 25000);
        temp = null; // object is now unreachable and eligible for GC
        System.gc();
        System.out.println("Temporary object dereferenced (eligible for GC).");
    }
}

