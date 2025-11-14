package Z4;

enum ComputerBrand {
    DELL, HP, LENOVO, ASUS, ACER, APPLE
}

// Класс Процессор
class Processor {
    private String model;
    private double frequency; // в GHz
    private int cores;

    public Processor(String model, double frequency, int cores) {
        this.model = model;
        this.frequency = frequency;
        this.cores = cores;
    }

    public String getModel() { return model; }
    public double getFrequency() { return frequency; }
    public int getCores() { return cores; }

    @Override
    public String toString() {
        return "Процессор: " + model + ", " + frequency + " GHz, " + cores + " ядер";
    }
}

class Memory {
    private String type;
    private int size; // в GB
    private double frequency; // в MHz

    public Memory(String type, int size, double frequency) {
        this.type = type;
        this.size = size;
        this.frequency = frequency;
    }

    public String getType() { return type; }
    public int getSize() { return size; }
    public double getFrequency() { return frequency; }

    @Override
    public String toString() {
        return "Память: " + type + ", " + size + " GB, " + frequency + " MHz";
    }
}

class Monitor {
    private String model;
    private double size; // в дюймах
    private String resolution;

    public Monitor(String model, double size, String resolution) {
        this.model = model;
        this.size = size;
        this.resolution = resolution;
    }

    public String getModel() { return model; }
    public double getSize() { return size; }
    public String getResolution() { return resolution; }

    @Override
    public String toString() {
        return "Монитор: " + model + ", " + size + "\", " + resolution;
    }
}

class Computer {
    private ComputerBrand brand;
    private Processor processor;
    private Memory memory;
    private Monitor monitor;
    private double price;

    public Computer(ComputerBrand brand, Processor processor, Memory memory, Monitor monitor, double price) {
        this.brand = brand;
        this.processor = processor;
        this.memory = memory;
        this.monitor = monitor;
        this.price = price;
    }

    public void turnOn() {
        System.out.println("Компьютер " + brand + " включен");
    }

    public void turnOff() {
        System.out.println("Компьютер " + brand + " выключен");
    }

    public void showSpecifications() {
        System.out.println("=== ХАРАКТЕРИСТИКИ КОМПЬЮТЕРА ===");
        System.out.println("Бренд: " + brand);
        System.out.println(processor);
        System.out.println(memory);
        System.out.println(monitor);
        System.out.println("Цена: $" + price);
    }

    public ComputerBrand getBrand() { return brand; }
    public Processor getProcessor() { return processor; }
    public Memory getMemory() { return memory; }
    public Monitor getMonitor() { return monitor; }
    public double getPrice() { return price; }
}

