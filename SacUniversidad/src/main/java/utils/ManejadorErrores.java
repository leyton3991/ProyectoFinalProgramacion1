package utils;

public class ManejadorErrores {
    public static void manejarError(String operacion, Exception e) {
        System.err.println("Error en " + operacion + ": " + e.getMessage());
    }
}