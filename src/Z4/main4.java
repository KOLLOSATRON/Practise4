package Z4;

public class main4 {
    public static void main(String[] args) {
        Processor processor = new Processor("Intel Core i7", 3.2, 8);
        Memory memory = new Memory("DDR4", 16, 3200);
        Monitor monitor = new Monitor("Dell UltraSharp", 27.0, "2560x1440");

        Computer computer = new Computer(ComputerBrand.DELL, processor, memory, monitor, 1200.0);

        computer.turnOn();
        computer.showSpecifications();
        computer.turnOff();
    }
}
