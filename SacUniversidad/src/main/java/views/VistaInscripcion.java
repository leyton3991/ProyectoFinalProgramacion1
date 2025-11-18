package views;

import controllers.InscripcionController;
import models.Inscripcion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class VistaInscripcion {
    private final InscripcionController controller;
    private final Scanner in = new Scanner(System.in);

    public VistaInscripcion(InscripcionController controller) { this.controller = controller; }

    public void mostrarMenu() {
        int op;
        do {
            System.out.println("  //////  Inscripciones ///////");
            System.out.println("1. Inscribir estudiante en curso");
            System.out.println("2. Listar todas");
            System.out.println("3. Buscar por rango de fechas");
            System.out.println("4. Volver");
            System.out.print("Opcion: ");
            while (!in.hasNextInt()) { System.out.print("Numero valido: "); in.next(); }
            op = in.nextInt(); in.nextLine();
            switch (op) {
                case 1 -> inscribir();
                case 2 -> listar();
                case 3 -> buscarFechas();
                case 4 -> {}
                default -> System.out.println("Opcion no valida");
            }
        } while (op != 4);
    }

    private void inscribir() {
        System.out.print("Codigo estudiante: "); String e = in.nextLine();
        System.out.print("Codigo curso: "); String c = in.nextLine();
        String r = controller.procesarInscripcion(e, c);
        System.out.println(r);
    }

    private void listar() {
        ArrayList<Inscripcion> todos = controller.listarTodas();
        if (todos.isEmpty()) System.out.println("No hay inscripciones.");
        else todos.forEach(System.out::println);
    }

    private void buscarFechas() {
        System.out.print("Inicio (YYYY-MM-DD): "); String si = in.nextLine();
        System.out.print("Fin (YYYY-MM-DD): "); String sf = in.nextLine();
        var res = controller.buscarPorRangoFechas(LocalDate.parse(si), LocalDate.parse(sf));
        if (res.isEmpty()) System.out.println("Sin resultados.");
        else res.forEach(System.out::println);
    }
}
