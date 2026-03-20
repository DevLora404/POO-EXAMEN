public class Circulo extends Figura implements Redimensionable {
    private double radio;

    public Circulo(String color, double radio) {
        super(color, "Circulo");
        this.radio = 1.0;
        setRadio(radio);
    }
    public void setRadio(double radio) {
        if (radio > 0) {
            this.radio = radio;
        }
    }
    public double getRadio() {
        return radio;
    }
    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
    @Override
    public void redimensionar(double factor) {
        radio *= factor;
    }
    @Override
    public void mostrarInfo() {
        System.out.println("Figura: " + getNombre() + " Color: " + getColor());
        System.out.printf("Area: %.2f Perimetro: %.2f%n", calcularArea(), calcularPerimetro());
    }
}