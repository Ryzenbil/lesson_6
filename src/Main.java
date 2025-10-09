import Compukter.*;

public class Main {

    public static void main(String[] args) {
        Basket basket9 = new Basket();
        basket9.add("Milk", 40, 1, 200);

        Basket basket8 = new Basket();
        basket8.add("Potato", 10, 5, 250);

        System.out.println("Average price of the product: " + Basket.getAveragePrice());


        Processor p1 = new Processor(3.5, 8, "Intel", 0.5);
        Memory m1 = new Memory("DDR4", 16, 0.2);
        Storage s1 = new Storage("SSD", 512, 0.3);
        Screen sc1 = new Screen(15.6, "IPS", 2.0);
        Keyboard k1 = new Keyboard("Mechanical", true, 0.8 );

        Computer c1 = new Computer("Asus", "Zenbook", p1, m1, s1, sc1, k1);

        System.out.println(c1);
    }
}