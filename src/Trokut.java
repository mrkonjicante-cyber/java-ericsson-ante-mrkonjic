public class Trokut extends Figura {

    private final double a;
    private final double b;
    private final double c;

    public Trokut(double a, double b, double c) {
        super("Trokut");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }

    @Override
    public double surface() {
        double s = (a + b + c) / 2;
        double povrsina = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        return povrsina;
    }

    @Override
    public double perimeter() {
        double opseg = a + b + c;
        return opseg;
    }
}