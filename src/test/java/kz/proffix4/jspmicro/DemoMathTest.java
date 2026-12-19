package kz.proffix4.jspmicro;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Модульный тест JUnit 5 для минимального JSP-приложения.
 */
class DemoMathTest {

    @Test
    void calculatesAndFormatsDemoValue() {
        // Проверяем корректность расчёта и форматирования
        assertEquals("x = 6927.892", DemoMath.format(DemoMath.calculate()));
    }
}
