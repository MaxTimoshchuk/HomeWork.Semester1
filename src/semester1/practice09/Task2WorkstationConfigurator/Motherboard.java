package semester1.practice09.Task2WorkstationConfigurator;

public class Motherboard {
    private final String model;
    private final String socketType;
    private final int maxExpansionSlots;

    public Motherboard(String model, String socketType, int maxExpansionSlots) {
        this.model = model;
        this.socketType = socketType;
        if (maxExpansionSlots < 1 || maxExpansionSlots > 8) {
            System.out.println("Попередження: кількість слотів має бути від 1 до 8, встановлено 4");
            this.maxExpansionSlots = 4;
        } else {
            this.maxExpansionSlots = maxExpansionSlots;
        }
    }

    public String getModel() {
        return model;
    }

    public String getSocketType() {
        return socketType;
    }

    public int getMaxExpansionSlots() {
        return maxExpansionSlots;
    }

    public boolean isSocketCompatible(String cpuSocket) {
        return socketType.equalsIgnoreCase(cpuSocket);
    }
}
