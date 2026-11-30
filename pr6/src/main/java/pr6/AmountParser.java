package pr6;

import java.math.BigDecimal;

// Класс для перевода рублей в копейки.
public final class AmountParser {

  // Запрещаем создание объектов, так как метод статический.
  private AmountParser() {}

  // Принимаем сумму в виде строки и возвращаем копейки.
  public static long parseAmount(String text) {
    try {

      // trim() удаляет пробелы в начале и конце строки.
      // replace() заменяет запятую точкой.
      // BigDecimal позволяет точно работать с десятичными числами.
      // movePointRight(2) умножает сумму на 100.
      // longValueExact() переводит число в long без округления.
      long kopecks = new BigDecimal(text.trim().replace(',', '.'))
              .movePointRight(2)
              .longValueExact();

      // Запрещаем нулевые и отрицательные суммы.
      if (kopecks <= 0) {
        throw new IllegalArgumentException("Сумма должна быть положительной");
      }

      // Возвращаем сумму в целых копейках.
      return kopecks;

      // Перехватываем ошибки формата и неточного преобразования.
    } catch (NumberFormatException | ArithmeticException exception) {

      // Выбрасываем понятное исключение, сохраняя исходную причину.
      throw new IllegalArgumentException("Неверный формат суммы: " + text, exception);
    }
  }
}

