package views;

import controllers.BusquedaController;
import models.Curso;
import models.Estudiante;
import models.Inscripcion;
import models.Profesor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class VistaBusqueda {
    private final BusquedaController controller;
    private final Scanner in = new Scanner(System.in);

    public VistaBusqueda(BusquedaController controller) { this.controller = controller; }

    public void mostrarMenu() {
        int op;
        do {
            System.out.println("//////// Busquedas Avanzadas ///////");
            System.out.println("1. Estudiantes por patron en nombre");
            System.out.println("2. Cursos con cupos bajos");
            System.out.println("3. Profesores con multiples cursos");
            System.out.println("4. Inscripciones entre fechas");
            System.out.println("5. Nombre mas largo");
            System.out.println("6. Volver");
            System.out.print("Opcion: ");
            while (!in.hasNextInt()) { System.out.print("Numero válido: "); in.next(); }
            op = in.nextInt(); in.nextLine();
            switch (op) {
                case 1 -> porPatron();
                case 2 -> cuposBajos();
                case 3 -> profFrecuentes();
                case 4 -> entreFechas();
                case 5 -> nombreMasLargo();
                case 6 -> {}
                default -> System.out.println("Opcion no valida");
            }
        } while (op != 6);
    }

    private void porPatron() {
        System.out.print("Patron: "); String p = in.nextLine();
        ArrayList<Estudiante> res = controller.buscarEstudiantesNombreContiene(p);
        if (res.isEmpty()) System.out.println("Sin resultados.");
        else res.forEach(System.out::println);
    }

    private void cuposBajos() {
        System.out.print("Limite: "); int lim = in.nextInt(); in.nextLine();
        ArrayList<Curso> res = controller.cursosConCuposBajos(lim);
        if (res.isEmpty()) System.out.println("Sin resultados.");
        else res.forEach(System.out::println);
    }

    private void profFrecuentes() {
        ArrayList<Profesor> res = controller.profesoresFrecuentes();
        if (res.isEmpty()) System.out.println("Sin resultados.");
        else res.forEach(System.out::println);
    }

    private void entreFechas() {
        System.out.print("Inicio (YYYY-MM-DD): "); String si = in.nextLine();
        System.out.print("Fin (YYYY-MM-DD): "); String sf = in.nextLine();
        ArrayList<Inscripcion> res = controller.inscripcionesEntre(LocalDate.parse(si), LocalDate.parse(sf));
        if (res.isEmpty()) System.out.println("Sin resultados.");
        else res.forEach(System.out::println);
    }

    private void nombreMasLargo() {
        System.out.println("Nombre mas largo: " + controller.nombreMasLargo());
    }
}
