public class UchBurchtuk extends Shape{
    private double a,b,c;

    public UchBurchtuk(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }


    @Override
    public double getPerimeter() {
        return a + b + c;
    }
}
