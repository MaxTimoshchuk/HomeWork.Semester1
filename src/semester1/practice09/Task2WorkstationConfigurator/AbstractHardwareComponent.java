package semester1.practice09.Task2WorkstationConfigurator;

public abstract class AbstractHardwareComponent {
    private final String modelName;
    private final double priceUah;

    public AbstractHardwareComponent(String modelName, double priceUah) {
        this.modelName = modelName;
        if (priceUah < 0) {
            System.out.println("Попередження: ціна не може бути від'ємною, встановлено 0.0");
            this.priceUah = 0.0;
        } else {
            this.priceUah = priceUah;
        }
    }
    public String getModelName() {
        return modelName;
    }
    public double getPriceUah() {
        return priceUah;
    }
    public abstract int getPowerWatts();

    public abstract double getBenchmarkScore();

    public abstract String getCategory();

    @Override
    public String toString() {
        return "[" + getCategory() + "] " + modelName + " (" + getPowerWatts() + " Вт | Score: " + getBenchmarkScore() + ")";
    }
}