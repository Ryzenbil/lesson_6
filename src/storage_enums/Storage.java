package storage_enums;

public class Storage {
    private final TypeOfStorage type;
    private final StorageMemoryCapacity memoryCapacity;
    private final double weight;
    public Storage (TypeOfStorage type, StorageMemoryCapacity memoryCapacity, double weight) {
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
