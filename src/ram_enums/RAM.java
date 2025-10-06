package ram_enums;

public class RAM {
    private final RamTypes type;
    private final RamMemoryCapacity memoryCapacity;
    private final double weight;
    public RAM(RamTypes type,  RamMemoryCapacity memoryCapacity, double weight) {
        this.type = type;
        this.memoryCapacity = memoryCapacity;
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public String toString() {
        return "type:" + type + ", memoryCapacity:" + memoryCapacity + ", weight:" + weight;
    }
}
