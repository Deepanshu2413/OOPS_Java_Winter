class EnergyGrid {
    private int buildingId;
    private String buildingName;
    private double unitsConsumed;
    private double ratePerUnit;

    public EnergyGrid(int id, String name, double units, double rate) {
        this.buildingId = id;
        this.buildingName = name;
        this.unitsConsumed = units;
        this.ratePerUnit = rate;
    }

    public double calculateBill() {
        return unitsConsumed * ratePerUnit;
    }

    public double calculateOptimizedBill() {
        double effectiveUnits = unitsConsumed > 500 ? unitsConsumed * 0.9 : unitsConsumed;
        return effectiveUnits * ratePerUnit;
    }

    public void displayDetails() {
        double originalBill = calculateBill();
        double optimizedBill = calculateOptimizedBill();
        double savings = originalBill - optimizedBill;

        System.out.printf(Locale.US, "Building ID: %d%n", buildingId);
        System.out.printf(Locale.US, "Building Name: %s%n", buildingName);
        System.out.printf(Locale.US, "Original Bill: %.1f%n", originalBill);
        System.out.printf(Locale.US, "Optimized Bill: %.1f%n", optimizedBill);
        System.out.printf(Locale.US, "Savings: %.1f%n", savings);
    }
}
