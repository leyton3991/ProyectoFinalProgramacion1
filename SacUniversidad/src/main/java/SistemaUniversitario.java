import controllers.*;
import views.*;
import utils.ManejadorErrores;

public class SistemaUniversitario {
    private EstudianteController estudianteController;
    private ProfesorController profesorController;
    private CursoController cursoController;
    private InscripcionController inscripcionController;
    private CalificacionController calificacionController;
    private ReporteController reporteController;
    private BusquedaController busquedaController;

    private MenuPrincipal menuPrincipal;
    private VistaEstudiante vistaEstudiante;
    private VistaProfesor vistaProfesor;
    private VistaCurso vistaCurso;
    private VistaInscripcion vistaInscripcion;
    private VistaCalificacion vistaCalificacion;
    private VistaReporte vistaReporte;
    private VistaBusqueda vistaBusqueda;

    public SistemaUniversitario() {
        estudianteController = new EstudianteController();
        profesorController = new ProfesorController();
        cursoController = new CursoController();
        inscripcionController = new InscripcionController(estudianteController, cursoController);
        calificacionController = new CalificacionController(inscripcionController);
        reporteController = new ReporteController(estudianteController, cursoController,
                inscripcionController, calificacionController);
        busquedaController = new BusquedaController(estudianteController, profesorController,
                cursoController, inscripcionController);

        vistaEstudiante = new VistaEstudiante(estudianteController);
        vistaProfesor = new VistaProfesor(profesorController);
        vistaCurso = new VistaCurso(cursoController, profesorController);
        vistaInscripcion = new VistaInscripcion(inscripcionController);
        vistaCalificacion = new VistaCalificacion(calificacionController);
        vistaReporte = new VistaReporte(reporteController);
        vistaBusqueda = new VistaBusqueda(busquedaController);

        menuPrincipal = new MenuPrincipal(vistaEstudiante, vistaProfesor, vistaCurso,
                vistaInscripcion, vistaCalificacion, vistaReporte, vistaBusqueda);
    }

    public void iniciar() {
        try {
            cargarDatosPrueba();
        } catch (Exception e) {
            ManejadorErrores.manejarError("cargarDatosPrueba", e);
        }
        menuPrincipal.mostrar();
    }

    private void cargarDatosPrueba() {
        // Estudiantes
        estudianteController.crear("EST000001","Roberto","Ramirez","roberto@universidad.edu","2000-05-15","Ingeniería de Sistemas",8.5,6);
        estudianteController.crear("EST000002","Ana","Garcia","ana@universidad.edu","2001-03-20","Medicina",9.2,4);
        estudianteController.crear("EST000003","Rosa","Ruiz","rosa@universidad.edu","1999-11-10","Ingeniería Civil",7.8,8);
        estudianteController.crear("EST000004","Mario","Lopez","mario@universidad.edu","2002-01-12","Derecho",7.0,3);
        estudianteController.crear("EST000005","Laura","Martinez","laura@universidad.edu","2003-07-02","Economía",8.9,5);

        // Profesores
        profesorController.crear("PRO001","Julio","Pérez","Ingeniería de Sistemas","julio.perez@universidad.edu");
        profesorController.crear("PRO002","Carolina","Mejía","Economía","carolina.mejia@universidad.edu");
        profesorController.crear("PRO003","Sofía","Ríos","Medicina","sofia.rios@universidad.edu");

        // Cursos
        cursoController.crear("CURSIS01","Programación I",3,30,"PRO001","Lun 8-10, Mie 8-10","A-201");
        cursoController.crear("CURSIS02","Estructuras de Datos",3,25,"PRO001","Mar 10-12, Jue 10-12","A-202");
        cursoController.crear("CURSECO01","Microeconomía",3,40,"PRO002","Lun 2-4, Mie 2-4","B-101");
        cursoController.crear("CURSMED01","Anatomía",4,35,"PRO003","Mar 8-10, Jue 8-10","C-301");

        // Prerrequisitos
        cursoController.agregarPrerrequisito("CURSIS02","CURSIS01");

        // Inscripciones
        inscripcionController.procesarInscripcion("EST000001","CURSIS01");
        inscripcionController.procesarInscripcion("EST000001","CURSIS02"); // debería advertir prerrequisito
        inscripcionController.procesarInscripcion("EST000002","CURSECO01");
        inscripcionController.procesarInscripcion("EST000003","CURSMED01");
        inscripcionController.procesarInscripcion("EST000005","CURSECO01");

        // Calificaciones
        calificacionController.registrarCalificacion("EST000001","CURSIS01",4.0,4.2,4.5);
        calificacionController.registrarCalificacion("EST000002","CURSECO01",3.5,3.7,3.9);
        calificacionController.registrarCalificacion("EST000003","CURSMED01",2.8,3.2,3.0);
    }
}