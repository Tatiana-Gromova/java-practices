package pr4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class InvoiceTest {
  @Test
  void printsAmountInRublesAndKopecks() {
    Invoice invoice = new Invoice("Счет №101", "Петров", 250050L);
    assertTrue(DocumentTest.capture(invoice::print).contains("Сумма: 2500,50 руб."));
  }

  @Test
  void printsTwoDigitsForKopecks() {
    Invoice invoice = new Invoice("Счет №102", "Петров", 1005L);
    assertTrue(DocumentTest.capture(invoice::print).contains("Сумма: 10,05 руб."));
  }

  @Test
  void rejectsNegativeAmount() {
    assertThrows(IllegalArgumentException.class, () -> new Invoice("Счет №103", "Петров", -1L));
  }
}
