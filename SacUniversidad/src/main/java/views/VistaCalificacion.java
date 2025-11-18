package views;

import controllers.CalificacionController;
import models.Calificacion;

import java.util.ArrayList;
import java.util.Scanner;

public class VistaCalificacion {
    private final CalificacionController controller;
    private final Scanner in = new Scanner(System.in);

    public VistaCalificacion(CalificacionController controller) { this.controller = controller; }

    public void mostrarMenu() {
        int op;
        do {
            System.out.println(" /////////  Calificaciones   ////////");
            System.out.println("1. Registrar calificacion");
            System.out.println("2. Listar todas");
            System.out.println("3. Promedio de estudiante");
            System.out.println("4. Volver");
            System.out.print("Opcion: ");
            while (!in.hasNextInt()) { System.out.print("Número valido: "); in.next(); }
            op = in.nextInt(); in.nextLine();
            switch (op) {
                case 1 -> registrar();
                case 2 -> listar();
                case 3 -> promedio();
                case 4 -> {}
                default -> System.out.println("Opcion no válida");
            }
        } while (op != 4);
    }

    private void registrar() {
        System.out.print("Codigo estudiante: "); String e = in.nextLine();
        System.out.print("Codigo curso: "); String c = in.nextLine();
        System.out.print("Nota 1: "); double n1 = in.nextDouble(); in.nextLine();
        System.out.print("Nota 2: "); double n2 = in.nextDouble(); in.nextLine();
        System.out.print("Nota Final: "); double nf = in.nextDouble(); in.nextLine();
        boolean ok = controller.registrarCalificacion(e, c, n1, n2, nf);
        System.out.println(ok ? "Registrada." : "No se pudo registrar (errores en datos ingresados).");
    }

    private void listar() {
        ArrayList<Calificacion> todos = controller.listarTodas();
        if (todos.isEmpty()) System.out.println("No hay calificaciones.");
        else todos.forEach(System.out::println);
    }

    private void promedio() {
        System.out.print("Codigo estudiante: "); String e = in.nextLine();
        double p = controller.promedioDeEstudiante(e);
        System.out.printf("Promedio ponderado: %.2f%n", p);
    }
}