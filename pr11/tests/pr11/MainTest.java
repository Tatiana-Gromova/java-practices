package pr11;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class MainTest {
    @Test
    void printsTenLinesPerThread() throws InterruptedException {
        // Проверяем все 30 строк и точный формат меток
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(buffer, false, StandardCharsets.UTF_8)) {
            BankPrinter.printLines(output);
        }

        List<String> lines = buffer.toString(StandardCharsets.UTF_8).lines().toList();
        assertEquals(30, lines.size());
        for (int thread = 0; thread < 3; thread++) {
            for (int line = 1; line <= 10; line++) {
                String expected = "bank#printer-" + thread + "#" + line;
                assertTrue(lines.contains(expected), expected);
            }
        }
    }

    @Test
    void synchronizedBalanceMatchesExpected() throws InterruptedException {
        // Проверяем, что synchronized сохраняет все пополнения
        assertEquals(2_000_000L, BankBalance.synchronizedBalance());
    }

    @Test
    void atomicBalanceMatchesExpected() throws InterruptedException {
        // Проверяем, что AtomicLong сохраняет все пополнения
        assertEquals(2_000_000L, BankBalance.atomicBalance());
    }

    @Test
    void poolMatchesSequentialCount() throws Exception {
        // Проверяем, что пул и последовательный подсчёт дают одинаковый результат
        int expected = EvenCounter.countEvenSequentially();
        assertEquals(40_000, expected);
        assertEquals(expected, EvenCounter.countEvenInPool());
    }
}
