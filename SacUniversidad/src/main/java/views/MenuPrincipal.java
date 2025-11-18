package views;

import java.util.Scanner;

public class MenuPrincipal {
    private final VistaEstudiante vistaEstudiante;
    private final VistaProfesor vistaProfesor;
    private final VistaCurso vistaCurso;
    private final VistaInscripcion vistaInscripcion;
    private final VistaCalificacion vistaCalificacion;
    private final VistaReporte vistaReporte;
    private final VistaBusqueda vistaBusqueda;
    private final Scanner in = new Scanner(System.in);

    public MenuPrincipal(VistaEstudiante ve, VistaProfesor vp, VistaCurso vc, VistaInscripcion vi,
                         VistaCalificacion vcal, VistaReporte vr, VistaBusqueda vb) {
        this.vistaEstudiante = ve;
        this.vistaProfesor = vp;
        this.vistaCurso = vc;
        this.vistaInscripcion = vi;
        this.vistaCalificacion = vcal;
        this.vistaReporte = vr;
        this.vistaBusqueda = vb;
    }

    public void mostrar() {
        int opcion;
        do {
            System.out.println("//////// SAC UNIVERSITARIO ///////");
            System.out.println("1. Gestionar estudiantes");
            System.out.println("2. Gestionar profesores");
            System.out.println("3. Gestionar cursos");
            System.out.println("4. Inscripciones");
            System.out.println("5. Calificaciones");
            System.out.println("6. Reportes");
            System.out.println("7. Busquedas avanzadas");
            System.out.println("8. Salir");
            System.out.print("Opcion: ");
            while (!in.hasNextInt()) { System.out.print("Número valido: "); in.next(); }
            opcion = in.nextInt(); in.nextLine();

            switch (opcion) {
                case 1 -> vistaEstudiante.mostrarMenu();
                case 2 -> vistaProfesor.mostrarMenu();
                case 3 -> vistaCurso.mostrarMenu();
                case 4 -> vistaInscripcion.mostrarMenu();
                case 5 -> vistaCalificacion.mostrarMenu();
                case 6 -> vistaReporte.mostrarMenu();
                case 7 -> vistaBusqueda.mostrarMenu();
                case 8 -> System.out.println("See you later!");
                default -> System.out.println("Opcion no valida.");
            }
        } while (opcion != 8);
    }
}


