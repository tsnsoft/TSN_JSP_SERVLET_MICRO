package kz.proffix4.jspmicro;

import java.util.Locale;

/**
 * Простейший вспомогательный класс вычислений для минимальной JSP-страницы.
 */
public final class DemoMath {

    private DemoMath() {
    }

    /** Выполняет демонстрационное вычисление. */
    public static double calculate() {
        return 123 * 56.3243223;
    }

    /** Форматирует число с тремя знаками после запятой. */
    public static String format(double x) {
        return String.format(Locale.US, "x = %.3f", x);
    }
}
