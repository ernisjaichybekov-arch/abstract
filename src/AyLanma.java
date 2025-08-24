public class AyLanma extends Shape {
    private double radius;

    public AyLanma(double radius) {
        this.radius = radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
}

}
