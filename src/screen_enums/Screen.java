package screen_enums;

public class Screen {
    private final ScreenDiagonal diagonal;
    private final ScreenTypes type;
    private final double weight;
    public Screen(ScreenTypes type, ScreenDiagonal diagonal, double weight) {
        this.type = type;
        this.diagonal = diagonal;
        this.weight = weight;
        }

    public double getWeight() {
        return weight;
    }

    public String toString() {
        return "diagonal:" + diagonal + ", type:" + type + ", weight:" + weight;
    }


}
