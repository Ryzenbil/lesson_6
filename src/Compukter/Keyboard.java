package Compukter;

public class Keyboard {
    private final String type;
    private final boolean backlight;
    private final double weight;

    public Keyboard(String type, boolean backlight, double weight) {
        this.type = type;
        this.backlight = backlight;
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public String toString() {
        return type + ", backlight: " + (backlight ? "yes" : "no") + weight + " kg";
    }
}
