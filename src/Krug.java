public class Krug extends Figura {

    private final double r;

    public Krug(double r) {
        super("Krug");
        this.r = r;
    }

    public double getR() {
        return r;
    }

    @Override
    public double surface() {
        return Math.PI * r * r;
    }

    @Override
    public double perimeter() {
        return Math.PI * 2 * r;
    }
}