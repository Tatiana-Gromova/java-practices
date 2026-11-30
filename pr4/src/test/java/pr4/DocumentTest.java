package pr4;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class DocumentTest {
  @Test
  void reportPrintsPageCount() {
    Report report = new Report("Отчет", "Иванов", 5);
    String output = capture(report::print);
    assertTrue(output.contains("Количество страниц: 5"));
    assertTrue(output.contains("Название: Отчет"));
  }

  @Test
  void contractPrintsPartyCount() {
    Contract contract = new Contract("Договор", "Петров", 2);
    assertTrue(capture(contract::print).contains("Количество сторон: 2"));
  }

  @Test
  void instanceofFindsOnlyReports() {
    assertTrue(
        capture(() -> Main.processDocument(new Report("Отчет", "Иванов", 5)))
            .contains("Найден отчет: Отчет"));
    assertFalse(
        capture(() -> Main.processDocument(new Contract("Договор", "Петров", 2)))
            .contains("Найден отчет"));
  }

  static String capture(Runnable action) {
    PrintStream original = System.out;
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    try {
      System.setOut(new PrintStream(bytes, true, StandardCharsets.UTF_8));
      action.run();
    } finally {
      System.setOut(original);
    }
    return bytes.toString(StandardCharsets.UTF_8);
  }
}
