package figuras;

public class Paralelogramo {

    private double base;
    private double altura;
    private String tipo;

    public Paralelogramo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void mostrar() {
        tipo = "Paralelogramo";

        System.out.println("Tipo: " + tipo);
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("Área: " + calcularArea());
        System.out.println("Perímetro: " + calcularPerimetro());
    }

    public double calcularArea() {
        return base * altura;
    }

    public double calcularPerimetro() {
        return 2 * (base + altura);
    }

    public boolean compararTamanyo(boolean exactitud, Paralelogramo paral) {

        if (exactitud) {
            return base == paral.base && altura == paral.altura;
        }

        return calcularArea() == paral.calcularArea();
    }
}