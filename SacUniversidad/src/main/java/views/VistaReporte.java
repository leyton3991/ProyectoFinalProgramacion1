package views;

import controllers.ReporteController;
import models.Estudiante;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class VistaReporte {
    private final ReporteController controller;
    private final Scanner in = new Scanner(System.in);

    public VistaReporte(ReporteController controller) { this.controller = controller; }

    public void mostrarMenu() {
        int op;
        do {
            System.out.println(" ////// Reportes //////");
            System.out.println("1. Ranking por carrera");
            System.out.println("2. Rendimiento por curso");
            System.out.println("3. Volver");
            System.out.print("Opción: ");
            while (!in.hasNextInt()) { System.out.print("Número valido: "); in.next(); }
            op = in.nextInt(); in.nextLine();
            switch (op) {
                case 1 -> ranking();
                case 2 -> rendimiento();
                case 3 -> {}
                default -> System.out.println("Opcion no valida");
            }
        } while (op != 3);
    }

    private void ranking() {
        System.out.print("Carrera: "); String car = in.nextLine();
        System.out.print("Top N: "); int n = in.nextInt(); in.nextLine();
        ArrayList<Estudiante> top = controller.rankingEstudiantes(car, n);
        if (top.isEmpty()) System.out.println("Sin resultados.");
        else top.forEach(System.out::println);
    }

    private void rendimiento() {
        LinkedHashMap<String, Double> mapa = controller.rendimientoPorCurso();
        if (mapa.isEmpty()) System.out.println("Sin datos.");
        else mapa.forEach((k,v) -> System.out.printf("%s -> %.2f%n", k, v));
    }
}
