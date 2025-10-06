package cpu_enums;

public class CPU {
    private final PossibleFrequency frequency;
    private final NumbersOfCores numberOfCores;
    private final PossibleVendors vendorCpu;
    private final double weight;
    public CPU(PossibleVendors vendorCpu, PossibleFrequency frequency, NumbersOfCores numberOfCores, double weight) {
        this.vendorCpu = vendorCpu;
        this.frequency = frequency;
        this.numberOfCores = numberOfCores;
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public String toString() {
        return "frequency:" + frequency + ", numberOfCores:" + numberOfCores + ", weight:" + weight;
    }

}
