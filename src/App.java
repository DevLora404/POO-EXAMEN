public class App {
    public static void main(String[] args) {
        Figura figura1 = new Rectangulo("rojo", 5.0, 3.0);
        Figura figura2 = new Circulo("azul", 4.0);
        Figura figura3 = new Rectangulo("verde", 6.0, 4.0);
        Figura figura4 = new Circulo("", 2.5);
        System.out.println("=== Figuras originales ===");
        figura1.mostrarInfo();
        figura2.mostrarInfo();
        figura3.mostrarInfo();
        figura4.mostrarInfo();
        ((Redimensionable) figura1).redimensionar(2.0);
        ((Redimensionable) figura2).redimensionar(2.0);
        System.out.println("\n=== Después de redimensionar x2.0 ===");
        figura1.mostrarInfo();
        figura2.mostrarInfo();
    }
}
