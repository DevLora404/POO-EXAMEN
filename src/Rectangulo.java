public class Rectangulo extends Figura implements Redimensionable {
    private double base;
    private double altura;
    public Rectangulo(String color, double base, double altura) {
        super(color, "Rectangulo");
        this.base = 1.0;
        this.altura = 1.0;
        setBase(base);
        setAltura(altura);
    }
    public void setBase(double base) {
        if (base > 0) {
            this.base = base;
        }
    }
    public void setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
        }
    }
    public double getBase() {
        return base;
    }
    public double getAltura() {
        return altura;
    }
    @Override
    public double calcularArea() {
        return base * altura;
    }
    @Override
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }
    @Override
    public void redimensionar(double factor) {
        base *= factor;
        altura *= factor;
    }
    @Override
    public void mostrarInfo() {
        System.out.println("Figura: " + getNombre() + " Color: " + getColor());
        System.out.printf("Area: %.2f Perimetro: %.2f%n", calcularArea(), calcularPerimetro());
    }
}