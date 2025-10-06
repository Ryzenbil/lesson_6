package computer_enums;

import cpu_enums.*;
import keyboard_enums.Keyboard;
import keyboard_enums.KeyboardType;
import keyboard_enums.isHaveBacklight;
import ram_enums.RAM;
import ram_enums.RamMemoryCapacity;
import ram_enums.RamTypes;
import screen_enums.Screen;
import screen_enums.ScreenDiagonal;
import screen_enums.ScreenTypes;
import storage_enums.Storage;
import storage_enums.StorageMemoryCapacity;
import storage_enums.TypeOfStorage;

public class Computer {
    private Storage storage;
    private RAM ram;
    private CPU cpu;
    private Screen screen;
    private Keyboard keyboard;
    private final Vendors vendor;
    private final String name;
    private double totalPcWeight = 0;
    private double weightCPU;
    private double weightStorage;
    private double weightRAM;
    private double weightKeyboard;
    private double weightScreen;

    public Computer(Vendors vendor, String name, Storage storage, RAM ram, CPU cpu, Screen screen, Keyboard keyboard) {
        this.vendor = vendor;
        this.name = name;
        this.storage = storage;
        this.ram = ram;
        this.cpu = cpu;
        this.screen = screen;
        this.keyboard = keyboard;
    }

    public Storage setStorage(TypeOfStorage type, StorageMemoryCapacity memoryCapacity, double weight) {
        weightStorage = weight;
        return new Storage(type, memoryCapacity, weight);
    }

    public Storage getStorage() {
        return storage;
    }

    public RAM setRAM(RamTypes type, RamMemoryCapacity memoryCapacity, double weight) {
        weightRAM = weight;
        return new RAM(type, memoryCapacity, weight);
    }

    public RAM getRAM() {
        return ram;
    }

    public CPU setCPU(PossibleVendors vendorCpu, PossibleFrequency frequency, NumbersOfCores numberOfCores, double weight) {
        weightCPU = weight;
        return new CPU(vendorCpu, frequency, numberOfCores, weight);
    }

    public CPU getCPU() {
        return cpu;
    }

    public Keyboard setKeyboard(isHaveBacklight isBacklight, KeyboardType type, int weight) {
        weightKeyboard = weight;
        return new Keyboard(isBacklight, type, weight);
    }

    public Keyboard getKeyboard() {
        return keyboard;
    }

    public Screen setScreen(ScreenTypes type, ScreenDiagonal diagonal, double weight) {
        weightScreen = weight;
        return new Screen(type, diagonal, weight);
    }

    public Screen getScreen() {
        return screen;
    }


    public double getTotalPcWeight() {
        totalPcWeight = totalPcWeight +
                cpu.getWeight() +
                storage.getWeight() +
                ram.getWeight() +
                keyboard.getWeight() +
                screen.getWeight();
        return totalPcWeight;
    }

    public String toString() {
        return "Computer: " + name + "\n" +
                "Vendor: " + vendor + "\n" +
                "CPU: " + cpu.toString() + "\n" +
                "Storage: " + storage.toString() + "\n" +
                "RAM: " + ram.toString() + "\n" +
                "Keyboard: " + keyboard.toString() + "\n" +
                "Screen: " + screen.toString();
    }



}
