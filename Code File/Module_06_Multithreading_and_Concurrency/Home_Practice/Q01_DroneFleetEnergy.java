class Drone {
    private final int id;
    private long energy;
    private static int created = 0;

    public Drone(int id, long initialEnergy) {
        this.id = id;
        this.energy = initialEnergy;
        created++;
    }

    public int getId() {
        return id;
    }

    public long getEnergy() {
        return energy;
    }

    public void recharge(long amount) {
        this.energy += amount;
    }

    public boolean executeMission(long cost) {
        if (this.energy >= cost) {
            this.energy -= cost;
            return true;
        }
        return false;
    }

    public Drone simulateUpgrade(long bonus) {
        return new Drone(this.id, this.energy + bonus);
    }

    public static int getCreated() {
        return created;
    }
}

class FleetInspector {
    public static boolean canDeploy(Drone drone, long minimum) {
        return drone.getEnergy() >= minimum;
    }

    public static long combinedEnergy(Drone a, Drone b) {
        return a.getEnergy() + b.getEnergy();
    }
}
