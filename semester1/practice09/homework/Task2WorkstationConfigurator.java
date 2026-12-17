package semester1.practice09.homework;

import java.util.Locale;

class Motherboard {
    private final String model;
    private final String socketType;
    private final int maxExpansionSlots;

    public Motherboard(String model, String socketType, int maxExpansionSlots) {
        this.model = model;
        this.socketType = socketType;
        this.maxExpansionSlots = Math.max(1, Math.min(8, maxExpansionSlots));
    }

    public String getModel() { return model; }
    public String getSocketType() { return socketType; }
    public int getMaxExpansionSlots() { return maxExpansionSlots; }

    public boolean isSocketCompatible(String cpuSocket) {
        return socketType.equalsIgnoreCase(cpuSocket);
    }
}

class PowerSupply {
    private final String model;
    private final int maxOutputWatts;
    private final double efficiency;

    public PowerSupply(String model, int maxOutputWatts, double efficiency) {
        this.model = model;
        this.maxOutputWatts = maxOutputWatts;
        this.efficiency = Math.max(0.80, Math.min(0.96, efficiency));
    }

    public String getModel() { return model; }
    public double getEfficiency() { return efficiency; }
    public int getSafeContinuousWatts() { return (int) (maxOutputWatts * 0.85); }

    public double calculateWallPowerDraw(int internalLoadWatts) {
        return internalLoadWatts / efficiency;
    }
}

abstract class HardwarePart {
    private final String modelName;
    private final double priceUah;

    public HardwarePart(String modelName, double priceUah) {
        this.modelName = modelName;
        this.priceUah = Math.max(0.0, priceUah);
    }

    public String getModelName() { return modelName; }
    public double getPriceUah() { return priceUah; }

    public abstract int getPowerWatts();
    public abstract double getBenchmarkScore();
    public abstract String getCategory();

    @Override
    public String toString() {
        return String.format(Locale.US, "[%s] %s (%d Вт | Score: %.1f)",
                getCategory(), modelName, getPowerWatts(), getBenchmarkScore());
    }
}

class Cpu extends HardwarePart {
    private final String socket;
    private final int cores;
    private final double boostClockGhz;
    private final int tdpWatts;

    public Cpu(String modelName, double priceUah, String socket, int cores, double boostClockGhz, int tdpWatts) {
        super(modelName, priceUah);
        this.socket = socket;
        this.cores = cores;
        this.boostClockGhz = boostClockGhz;
        this.tdpWatts = tdpWatts;
    }

    public String getSocket() { return socket; }

    @Override
    public int getPowerWatts() { return tdpWatts; }

    @Override
    public double getBenchmarkScore() { return cores * boostClockGhz * 120.0; }

    @Override
    public String getCategory() { return "CPU"; }
}

class Gpu extends HardwarePart {
    private final int vramGb;
    private final int tensorCores;
    private final int boardPowerWatts;

    public Gpu(String modelName, double priceUah, int vramGb, int tensorCores, int boardPowerWatts) {
        super(modelName, priceUah);
        this.vramGb = vramGb;
        this.tensorCores = tensorCores;
        this.boardPowerWatts = boardPowerWatts;
    }

    @Override
    public int getPowerWatts() { return boardPowerWatts; }

    @Override
    public double getBenchmarkScore() { return vramGb * 250.0 + tensorCores * 1.5; }

    @Override
    public String getCategory() { return "GPU"; }
}

class SsdDrive extends HardwarePart {
    private final int readSpeedMbSec;
    private final int[] speedSamples;

    public SsdDrive(String modelName, double priceUah, int readSpeedMbSec, int[] speedSamples) {
        super(modelName, priceUah);
        this.readSpeedMbSec = readSpeedMbSec;
        this.speedSamples = speedSamples == null ? new int[0] : speedSamples.clone();
    }

    public int[] getSpeedSamples() {
        return speedSamples.clone();
    }

    @Override
    public int getPowerWatts() { return 12; }

    @Override
    public double getBenchmarkScore() { return readSpeedMbSec * 0.25; }

    @Override
    public String getCategory() { return "NVMe SSD"; }
}

class Workstation {
    private final String buildName;
    private final Motherboard motherboard;
    private final PowerSupply psu;
    private final HardwarePart[] components;
    private int componentCount;

    public Workstation(String buildName, Motherboard motherboard, PowerSupply psu) {
        this.buildName = buildName;
        this.motherboard = motherboard;
        this.psu = psu;
        this.components = new HardwarePart[motherboard.getMaxExpansionSlots()];
    }

    public boolean installComponent(HardwarePart comp) {
        if (comp == null || componentCount >= motherboard.getMaxExpansionSlots()) {
            System.out.println("Помилка: неможливо встановити комплектуючу.");
            return false;
        }
        if (comp instanceof Cpu cpu && !motherboard.isSocketCompatible(cpu.getSocket())) {
            System.out.println("Відмова: процесор " + cpu.getModelName() + " (" + cpu.getSocket()
                    + ") не підходить до плати " + motherboard.getModel() + " (" + motherboard.getSocketType() + ").");
            return false;
        }
        int projectedPower = getTotalPowerWatts() + comp.getPowerWatts();
        if (projectedPower > psu.getSafeContinuousWatts()) {
            System.out.println("Відмова: сумарне навантаження " + projectedPower
                    + " Вт перевищує безпечний ліміт БЖ (" + psu.getSafeContinuousWatts() + " Вт).");
            return false;
        }
        components[componentCount++] = comp;
        System.out.println("Встановлено: " + comp);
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
        double sum = 0.0;
        for (int i = 0; i < componentCount; i++) {
            sum += components[i].getBenchmarkScore();
        }
        return sum;
    }

    public double getTotalBuildPrice() {
        double sum = 0.0;
        for (int i = 0; i < componentCount; i++) {
            sum += components[i].getPriceUah();
        }
        return sum;
    }

    @Override
    public String toString() {
        int totalPower = getTotalPowerWatts();
        double wallPower = psu.calculateWallPowerDraw(totalPower);
        String status = totalPower <= psu.getSafeContinuousWatts() ? "Стабільно" : "Ризик перевантаження";
        return String.format(Locale.US,
                "Збірка '%s':%n"
                        + "  Плата: %s (Socket %s, слотів %d/%d)%n"
                        + "  БЖ: %s (ліміт %d Вт, ККД %.0f%%)%n"
                        + "  Споживання: %d Вт (з розетки %.2f Вт) - %s%n"
                        + "  Продуктивність: %.2f балів%n"
                        + "  Вартість: %.2f грн",
                buildName, motherboard.getModel(), motherboard.getSocketType(),
                componentCount, motherboard.getMaxExpansionSlots(),
                psu.getModel(), psu.getSafeContinuousWatts(), psu.getEfficiency() * 100,
                totalPower, wallPower, status, getTotalSystemScore(), getTotalBuildPrice());
    }
}

public class Task2WorkstationConfigurator {
    public static void main(String[] args) {
        Motherboard motherboard = new Motherboard("ASUS ROG B650", "AM5", 4);
        PowerSupply psu = new PowerSupply("Seasonic 750W Gold", 750, 0.90);
        Workstation pc = new Workstation("DeepLearning-Rig", motherboard, psu);

        pc.installComponent(new Cpu("Intel Core i9", 45000.0, "LGA1700", 24, 6.0, 253));
        pc.installComponent(new Cpu("AMD Ryzen 9 7950X", 33000.0, "AM5", 16, 5.7, 170));
        pc.installComponent(new Gpu("NVIDIA RTX 4080 Super", 41000.0, 16, 552, 320));

        int[] samples = {7401, 7450, 7437};
        SsdDrive ssd = new SsdDrive("Samsung 990 Pro 2TB", 4900.0, 7450, samples);
        samples[0] = 100;
        pc.installComponent(ssd);
        System.out.println("Перший замір SSD всередині об'єкта: " + ssd.getSpeedSamples()[0] + " МБ/с");

        System.out.println("\n" + pc);
    }
}
