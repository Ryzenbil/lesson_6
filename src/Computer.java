import java.util.stream.Collector;

public class Computer {

    private final String vendor;
    private final String model;
    private Processor processor;
    private Memory memory;
    private Storage storage;
    private Screen screen;
    private Keyboard keyboard;

    public Computer(String vendor, String model,  Processor processor, Memory memory,
                    Storage storage,
                    Screen screen, Keyboard keyboard) {
        this.vendor = vendor;
        this.model = model;
        this.processor = processor;
        this.memory = memory;
        this.storage = storage;
        this.screen = screen;
        this.keyboard = keyboard;

    }

    public double getTotalWeight() {
        return processor.getWeight() + memory.getWeight() + storage.getWeight() + screen.getWeight()
                + keyboard.getWeight();
    }

    public String toString() {
        return "Computer: " + vendor + " " + model + "\n" +
                "Processor: " + processor + "\n" + "Memory: " + memory + "\n" +
                "Storage: " + storage + "\n" + "Screen: " + screen + "\n" +
                "Keyboard: " + keyboard + "\n" + "Total weight: " + getTotalWeight();


    }
}
