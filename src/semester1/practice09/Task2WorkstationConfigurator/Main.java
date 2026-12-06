package semester1.practice09.Task2WorkstationConfigurator;

public class Main {
    public static void main(String[] args) {
        Motherboard board = new Motherboard("ASUS ROG B650", "AM5", 4);
        PowerSupplyUnit psu = new PowerSupplyUnit("Seasonics 750W Gold", 750, 0.90);
        WorkstationPC pc = new WorkstationPC("DeepLearning-Rig", board, psu);

        ProcessorUnit intel = new ProcessorUnit("Intel Core i9", 21000.0, "LGA1700", 24, 5.8, 125);
        ProcessorUnit ryzen = new ProcessorUnit("AMD Ryzen 9 7950X", 27900.0, "AM5", 16, 5.7, 170);
        GraphicsAccelerator gpu = new GraphicsAccelerator("NVIDIA RTX 4080 Super", 42000.0, 16, 552, 320);
        NvmeSsdDrive ssd = new NvmeSsdDrive("Samsung 990 Pro 2TB", 9000.0, 2000, 7450,
                new int[]{7450, 7380, 7410});
        int[] copy = ssd.getSpeedSamples();
        copy[0] = 0;

        AbstractHardwareComponent[] parts = {intel, ryzen, gpu, ssd};

        System.out.println("================ КОНФІГУРАТОР РОБОЧОЇ СТАНЦІЇ (КОМПОЗИЦІЯ) ================");
        System.out.println("[ПЕРЕВІРКА СУМІСНОСТІ]:");
        for (AbstractHardwareComponent part : parts) {
            if (pc.installComponent(part)) {
                System.out.println(" Встановлено: " + part);
            }
        }

        System.out.println();
        System.out.println(pc);
        System.out.println("===========================================================================");
    }
}
