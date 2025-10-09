package Compukter;

public class Processor {
    private final double frequency;
    private final int cores;
    private final  String manufacturer;
    private final double weight;

    public Processor(double frequency, int cores, String manufacturer, double weight) {
        this.frequency = frequency;
        this.cores = cores;
        this.manufacturer = manufacturer;
        this.weight = weight;

    }

    public double getWeight() {
        return weight;
    }

    public String toString() {
        return manufacturer + ", " + frequency + " GHz, " + cores + " cores, " + weight + " kg";
    }

}
