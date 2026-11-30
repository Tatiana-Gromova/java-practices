package pr11;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class MainTest {
    @Test
    void printsTenLinesPerThread() throws InterruptedException {
        // Проверяем, что каждый поток печатает десять маркированных строк
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(buffer, false, StandardCharsets.UTF_8)) {
            Main.printBankLines(output);
        }

        List<String> lines = buffer.toString(StandardCharsets.UTF_8).lines().toList();
        assertEquals(30, lines.size());
        for (int thread = 1; thread <= 3; thread++) {
            String label = "[bank-" + thread + "]";
            assertEquals(10, lines.stream().filter(line -> line.startsWith(label)).count());
        }
    }

    @Test
    void synchronizedBalanceMatchesExpected() throws InterruptedException {
        // Проверяем, что synchronized сохраняет все пополнения
        assertEquals(2_000_000L, Main.synchronizedBalance());
    }

    @Test
    void atomicBalanceMatchesExpected() throws InterruptedException {
        // Проверяем, что AtomicLong сохраняет все пополнения
        assertEquals(2_000_000L, Main.atomicBalance());
    }

    @Test
    void poolMatchesSequentialCount() throws Exception {
        // Проверяем, что пул и последовательный подсчёт дают одинаковый результат
        int expected = Main.countEven(1, 80_000);
        assertEquals(40_000, expected);
        assertEquals(expected, Main.countEvenInPool());
    }
}
