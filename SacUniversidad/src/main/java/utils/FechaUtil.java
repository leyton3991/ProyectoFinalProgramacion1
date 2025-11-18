package utils;

import java.time.LocalDate;

public class FechaUtil {
    public static LocalDate parseISO(String iso) {
        return LocalDate.parse(iso.trim());
    }
}