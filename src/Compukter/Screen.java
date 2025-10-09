package Compukter;

public class Screen {
    private final double diagonal;
    private final String type;
    private final double weight;

    public Screen(double diagonal, String type, double weight) {
        this.diagonal = diagonal;
        this.type = type;
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }
    public String toString() {
        return diagonal + ", " + type + ", " + weight + " kg";
    }
}
