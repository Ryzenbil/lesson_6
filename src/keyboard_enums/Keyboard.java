package keyboard_enums;

public class Keyboard {
    private final KeyboardType type;
    private final isHaveBacklight isBacklight;
    private final double weight;
    public Keyboard(isHaveBacklight isBacklight, KeyboardType type, double weight) {
        this.isBacklight = isBacklight;
        this.type = type;
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public String toString() {
        return "type:" + type + ", isBacklight:" + isBacklight + ", weight:" + weight;
    }
}
