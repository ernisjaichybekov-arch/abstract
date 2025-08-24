public class Kvadrat extends Shape{
    private double a;

    public Kvadrat(double a) {
        this.a = a;
    }
    @Override
    public double getPerimeter() {
        return 4 * a;
    }
}
