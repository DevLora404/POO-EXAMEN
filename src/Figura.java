public abstract class Figura {
    private String color;
    private String nombre;
    public Figura(String color, String nombre) {
        setColor(color);
        setNombre(nombre);
    }
    public void setColor(String color) {
        if (color == null || color.isEmpty()) {
            this.color = "negro";
        } else {
            this.color = color;
        }
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getColor() {
        return color;
    }
    public String getNombre() {
        return nombre;
    }
    public abstract double calcularArea();
    public abstract double calcularPerimetro();
    public void mostrarInfo() {
        System.out.println("Figura: " + nombre + " Color: " + color);
    }
}