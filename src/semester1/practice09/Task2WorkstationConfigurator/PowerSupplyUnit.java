package semester1.practice09.Task2WorkstationConfigurator;

public class PowerSupplyUnit {
    private final String model;
    private final int maxOutputWatts;
    private final double efficiencyCoefficient;

    public PowerSupplyUnit(String model, int maxOutputWatts, double efficiencyCoefficient) {
        this.model = model;
        this.maxOutputWatts = maxOutputWatts;
        if (efficiencyCoefficient < 0.80 || efficiencyCoefficient > 0.96) {
            System.out.println("Попередження: ККД має бути в межах 0.80-0.96, встановлено 0.90");
            this.efficiencyCoefficient = 0.90;
        } else {
            this.efficiencyCoefficient = efficiencyCoefficient;
        }
    }
    public String getModel() {
        return model;
    }

    public int getEfficiencyPercent() {
        return (int) Math.round(efficiencyCoefficient * 100);
    }

    public int getSafeContinuousWatts() {
        return (int) (maxOutputWatts * 0.85);
    }

    public double calculateWallPowerDraw(int internalLoadWatts) {
        return internalLoadWatts / efficiencyCoefficient;
    }
}
