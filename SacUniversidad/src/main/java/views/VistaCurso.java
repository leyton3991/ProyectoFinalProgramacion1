package views;

import controllers.CursoController;
import controllers.ProfesorController;
import models.Curso;

import java.util.ArrayList;
import java.util.Scanner;

public class VistaCurso {
    private final CursoController controller;
    private final ProfesorController profesorController;
    private final Scanner in = new Scanner(System.in);

    public VistaCurso(CursoController controller, ProfesorController profesorController) {
        this.controller = controller;
        this.profesorController = profesorController;
    }

    public void mostrarMenu() {
        int op;
        do {
            System.out.println(" ////// Cursos ///// ");
            System.out.println("1. Crear curso");
            System.out.println("2. Agregar prerrequisito");
            System.out.println("3. Listar todos");
            System.out.println("4. Volver");
            System.out.print("Opcion: ");
            while (!in.hasNextInt()) { System.out.print("Número valido: "); in.next(); }
            op = in.nextInt(); in.nextLine();
            switch (op) {
                case 1 -> crear();
                case 2 -> agregarPre();
                case 3 -> listar();
                case 4 -> {}
                default -> System.out.println("Opcion no válida");
            }
        } while (op != 4);
    }

    private void crear() {
        System.out.print("Codigo: "); String cod = in.nextLine();
        System.out.print("Nombre: "); String nom = in.nextLine();
        System.out.print("Creditos (1-5): "); int cred = in.nextInt(); in.nextLine();
        System.out.print("Cupo máximo (1-80): "); int cupo = in.nextInt(); in.nextLine();
        System.out.print("Codigo profesor (PRO###): "); String prof = in.nextLine();
        System.out.print("Horario: "); String hor = in.nextLine();
        System.out.print("Salon: "); String sal = in.nextLine();
        boolean ok = controller.crear(cod, nom, cred, cupo, prof, hor, sal);
        System.out.println(ok ? "Creado." : "No se pudo crear (valide datos).");
    }

    private void agregarPre() {
        System.out.print("Curso: "); String c = in.nextLine();
        System.out.print("Prerrequisito: "); String p = in.nextLine();
        controller.agregarPrerrequisito(c, p);
        System.out.println("Prerrequisito agregado (si existia el curso).");
    }

    private void listar() {
        ArrayList<Curso> todos = controller.listarTodos();
        if (todos.isEmpty()) System.out.println("No hay cursos.");
        else todos.forEach(System.out::println);
    }
}