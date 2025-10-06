import computer_enums.Computer;
import computer_enums.Vendors;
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

public class Main {
        public static void main(String[] args) {
//            Basket basket = new Basket();
//            basket.add("banana", 70, 3, 70);
//            basket.add("Tomato", 50, 10, 60);
//            basket.add("Pineapple", 600, 1, 470);
//
//            Basket basket2 = new Basket();
//            basket2.add("apple", 65, 5, 80);
//            System.out.println(basket.getTotalPrice());
//            System.out.println(basket.getTotalProductsCount());
//            System.out.println(basket.getAverageProductPrice());
//            System.out.println(basket.getAverageBasketPrice());
            CPU cpu = new CPU(PossibleVendors.ADM, PossibleFrequency.FREQUENCY_2500, NumbersOfCores.FOUR, 60);
            Storage storage = new Storage(TypeOfStorage.HDD, StorageMemoryCapacity.MemoryCapacity_1024, 100);
            Keyboard keyboard = new Keyboard(isHaveBacklight.YES, KeyboardType.MECHANICAL, 300);
            RAM ram = new RAM(RamTypes.DRAM, RamMemoryCapacity.MemoryCapacity_16, 100);
            Screen screen = new Screen(ScreenTypes.TN, ScreenDiagonal.ScreenDiagonal_15, 500);
            Computer computer = new Computer(Vendors.LENOVO, "PC1", storage, ram, cpu, screen, keyboard);

            System.out.println(computer.toString());
            System.out.println(computer.getTotalPcWeight());

        }
    }
