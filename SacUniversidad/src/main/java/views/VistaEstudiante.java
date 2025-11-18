package views;

import controllers.EstudianteController;
import models.Estudiante;

import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

public class VistaEstudiante {
    private final EstudianteController controller;
    private final Scanner in = new Scanner(System.in);

    public VistaEstudiante(EstudianteController controller) {
        this.controller = controller;
    }

    public void mostrarMenu() {
        int op;
        do {
            System.out.println("  ////// Estudiantes //////");
            System.out.println("1. Crear estudiante");
            System.out.println("2. Buscar por codigo");
            System.out.println("3. Listar todos");
            System.out.println("4. Actualizar");
            System.out.println("5. Eliminar");
            System.out.println("6. Volver");
            System.out.print("Opcion: ");
            while (!in.hasNextInt()) { System.out.print("Número valido: "); in.next(); }
            op = in.nextInt(); in.nextLine();
            switch (op) {
                case 1 -> crear();
                case 2 -> buscar();
                case 3 -> listar();
                case 4 -> actualizar();
                case 5 -> eliminar();
                case 6 -> {}
                default -> System.out.println("Opcion no valida");
            }
        } while (op != 6);
    }

    private void crear() {
        System.out.print("Codigo (EST######): "); String cod = in.nextLine();
        System.out.print("Nombres: "); String nom = in.nextLine();
        System.out.print("Apellidos: "); String ape = in.nextLine();
        System.out.print("Email (@universidad.edu): "); String email = in.nextLine();
        System.out.print("Fecha nacimiento (YYYY-MM-DD): "); String fn = in.nextLine();
        System.out.print("Carrera: "); String car = in.nextLine();
        System.out.print("Promedio (0-10): "); double prom = in.nextDouble(); in.nextLine();
        System.out.print("Semestre: "); int sem = in.nextInt(); in.nextLine();
        boolean ok = controller.crear(cod, nom, ape, email, fn, car, prom, sem);
        System.out.println(ok ? "Creado." : "No se pudo crear (los datos ingresados son incorrectos).");
    }

    private void buscar() {
        System.out.print("Codigo: "); String cod = in.nextLine();
        Optional<Estudiante> e = controller.buscarPorCodigo(cod);
        System.out.println(e.map(Estudiante::toString).orElse("No encontrado"));
    }

    private void listar() {
        ArrayList<Estudiante> todos = controller.listarTodos();
        if (todos.isEmpty()) System.out.println("No hay estudiantes.");
        else todos.forEach(System.out::println);
    }

    private void actualizar() {
        System.out.print("Codigo: "); String cod = in.nextLine();
        System.out.print("Nuevo email: "); String email = in.nextLine();
        System.out.print("Nueva carrera: "); String car = in.nextLine();
        System.out.print("Nuevo promedio: "); double p = in.nextDouble(); in.nextLine();
        System.out.print("Nuevo semestre: "); int s = in.nextInt(); in.nextLine();
        boolean ok = controller.actualizar(cod, email, car, p, s);
        System.out.println(ok ? "Actualizado." : "No se pudo actualizar.");
    }

    private void eliminar() {
        System.out.print("Codigo: "); String cod = in.nextLine();
        boolean ok = controller.eliminar(cod);
        System.out.println(ok ? "Eliminado." : "No se encontro el estudiante.");
    }
}
