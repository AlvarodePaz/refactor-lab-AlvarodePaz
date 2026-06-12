package app;

import figuras.Paralelogramo;

public class AppRectangulo {

    public static void main(String[] args) {

        Paralelogramo p1 = new Paralelogramo(10, 5);
        Paralelogramo p2 = new Paralelogramo(10, 5);

        p1.mostrar();

        if (p1.compararTamanyo(true, p2)) {
            System.out.println("Los paralelogramos tienen el mismo tamaño.");
        } else {
            System.out.println("Los paralelogramos son diferentes.");
        }
    }
}