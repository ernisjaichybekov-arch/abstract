public class Main {
    public static void main(String[] args) {

        Shape t1 = new TikBurchtuk(5, 10);
        Shape t2 = new Kvadrat(6);
        Shape t3 = new AyLanma(7);
        Shape t4 = new UchBurchtuk(3, 4, 5);
        Shape t5 = new Parallelogram(8, 12);

        System.out.println("TikBurchtuk perimetri: " + t1.getPerimeter());
        System.out.println("Kvadrat perimetri: " + t2.getPerimeter());
        System.out.println("AyLanma perimetri: " + t3.getPerimeter());
        System.out.println("UchBurchtuk perimetri: " + t4.getPerimeter());
        System.out.println("Parallelogram perimetri: " + t5.getPerimeter());
}

}