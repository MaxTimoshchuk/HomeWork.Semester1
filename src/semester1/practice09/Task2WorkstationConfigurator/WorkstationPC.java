package semester1.practice09.Task2WorkstationConfigurator;

public class WorkstationPC {
    private final String buildName;
    private final Motherboard motherboard;
    private final PowerSupplyUnit psu;
    private final AbstractHardwareComponent[] components;
    private int componentCount;

    public WorkstationPC(String buildName, Motherboard motherboard, PowerSupplyUnit psu) {
        this.buildName = buildName;
        this.motherboard = motherboard;
        this.psu = psu;
        this.components = new AbstractHardwareComponent[motherboard.getMaxExpansionSlots()];
    }

    public boolean installComponent(AbstractHardwareComponent comp) {
        if (comp == null) {
            return false;
        }

        if (componentCount >= motherboard.getMaxExpansionSlots()) {
            System.out.println("Відмова: на платі " + motherboard.getModel() + " немає вільних слотів!");
            return false;
        }

        if (comp.getCategory().equals("CPU")) {
            ProcessorUnit cpu = (ProcessorUnit) comp;
            if (!motherboard.isSocketCompatible(cpu.getSocket())) {
                System.out.println("Відмова: Процесор " + cpu.getModelName() + " (" + cpu.getSocket()
                        + ") несумісний із платою " + motherboard.getModel()
                        + " (Сокет " + motherboard.getSocketType() + ")!");
                return false;
            }
        }

        if (getTotalPowerWatts() + comp.getPowerWatts() > psu.getSafeContinuousWatts()) {
            System.out.println("Відмова: " + comp.getModelName() + " перевантажить блок живлення "
                    + psu.getModel() + " (ліміт " + psu.getSafeContinuousWatts() + " Вт)!");
            return false;
        }

        components[componentCount] = comp;
        componentCount++;
        return true;
    }

    public int getTotalPowerWatts() {
        int sum = 0;
        for (int i = 0; i < componentCount; i++) {
            sum += components[i].getPowerWatts();
        }
        return sum;
    }

    public double getTotalSystemScore() {
        double sum = 0;
        for (int i = 0; i < componentCount; i++) {
            sum += components[i].getBenchmarkScore();
        }
        return sum;
    }

    public double getTotalBuildPrice() {
        double sum = 0;
        for (int i = 0; i < componentCount; i++) {
            sum += components[i].getPriceUah();
        }
        return sum;
    }

    @Override
    public String toString() {
        int power = getTotalPowerWatts();
        String status = power <= psu.getSafeContinuousWatts() ? "СТАБІЛЬНО!" : "ПЕРЕВАНТАЖЕННЯ!";
        return "[ПАСПОРТ ЗБІРКИ '" + buildName + "']:  Материнська плата: " + motherboard.getModel() + " (Socket: " + motherboard.getSocketType() + ", Слотів: " + componentCount + "/" + motherboard.getMaxExpansionSlots() + ")" + "  Блок живлення:     " + psu.getModel() + " (Безпечний ліміт 85%: " + psu.getSafeContinuousWatts() + " Вт, ККД: " + psu.getEfficiencyPercent() + "%)" + "  Внутрішнє споживання: " + power + " Вт (З розетки з урахуванням ККД: " + psu.calculateWallPowerDraw(power) + " Вт) -> " + status + "  Сумарний індекс продуктивності: " + getTotalSystemScore() + " балів" + "  Загальна вартість конфігурації: " + getTotalBuildPrice() + " грн";
    }
}