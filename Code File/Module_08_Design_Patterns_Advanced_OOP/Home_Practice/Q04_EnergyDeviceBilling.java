class EnergyDevice {
    private double units;
    private double rate;
    private double cost;
    private String source;

    public void set_units(double u) {
        this.units = u;
    }

    public void set_rate(double r) {
        this.rate = r;
    }

    public void set_source(String s) {
        this.source = s;
    }

    public void calculate_cost() {
        this.cost = this.units * this.rate;
    }

    public double get_cost() {
        return this.cost;
    }

    public boolean matches(EnergyDevice other) {
        if (other == null) {
            return false;
        }
        boolean sameCost = this.cost == other.cost;
        boolean sameSource = (this.source == null && other.source == null)
                || (this.source != null && this.source.equals(other.source));
        return sameCost && sameSource;
    }
}

abstract class BillingPolicy {
    public abstract double bill(EnergyDevice device);
}

class StandardBilling extends BillingPolicy {
    @Override
    public double bill(EnergyDevice device) {
        return device.get_cost();
    }
}

class ServiceBilling extends BillingPolicy {
    private double fee;

    public ServiceBilling(double fee) {
        this.fee = fee;
    }

    @Override
    public double bill(EnergyDevice device) {
        return device.get_cost() + this.fee;
    }
}
