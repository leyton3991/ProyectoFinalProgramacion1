package views;

import controllers.ProfesorController;
import models.Profesor;

import java.util.ArrayList;
import java.util.Scanner;

public class VistaProfesor {
    private final ProfesorController controller;
    private final Scanner in = new Scanner(System.in);

    public VistaProfesor(ProfesorController controller) { this.controller = controller; }

    public void mostrarMenu() {
        int op;
        do {
            System.out.println("//////  Profesores //////");
            System.out.println("1. Crear profesor");
            System.out.println("2. Listar todos");
            System.out.println("3. Volver");
            System.out.print("Opcion: ");
            while (!in.hasNextInt()) { System.out.print("Numero valido: "); in.next(); }
            op = in.nextInt(); in.nextLine();
            switch (op) {
                case 1 -> crear();
                case 2 -> listar();
                case 3 -> {}
                default -> System.out.println("Opcion no valida");
            }
        } while (op != 3);
    }

    private void crear() {
        System.out.print("Codigo (PRO###): "); String cod = in.nextLine();
        System.out.print("Nombres: "); String nom = in.nextLine();
        System.out.print("Apellidos: "); String ape = in.nextLine();
        System.out.print("Especialidad: "); String esp = in.nextLine();
        System.out.print("Email: "); String email = in.nextLine();
        boolean ok = controller.crear(cod, nom, ape, esp, email);
        System.out.println(ok ? "Creado." : "No se pudo crear (valide datos).");
    }

    private void listar() {
        ArrayList<Profesor> todos = controller.listarTodos();
        if (todos.isEmpty()) System.out.println("No hay profesores.");
        else todos.forEach(System.out::println);
    }
}