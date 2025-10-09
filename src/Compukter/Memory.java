package Compukter;

public class Memory {
    private final String type;
    private final int volume;
    private final double weight;

    public Memory(String type, int volume, double weight) {
        this.type = type;
        this.volume = volume;
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public String toString() {
        return type + ", " + volume + ", " + weight + " kg";
    }
}
