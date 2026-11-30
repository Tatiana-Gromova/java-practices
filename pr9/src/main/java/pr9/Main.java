package pr9;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    Path folder = Path.of("data/v06");
    Path input = folder.resolve("orders.txt");
    Path copy = folder.resolve("orders_copy.txt");
    Path output = Path.of("output.txt");

    try {
      // Копируем исходный файл, не перезаписывая существующую копию.
      if (FileUtils.copy(input, copy)) {
        System.out.println("Копия создана: " + copy);
      } else {
        System.out.println("Копия уже существует: " + copy);
      }

      // Статистика исходного файла: строки, слова и символы.
      List<String> lines = FileUtils.readLines(input);
      System.out.println("Строк: " + lines.size());
      System.out.println("Слов: " + FileUtils.countWords(lines));
      System.out.println("Символов: " + FileUtils.countCharacters(lines));

      // Оставляем только заказы с суммой от 1000 включительно.
      int count = FileUtils.filterOrders(input, output);
      System.out.println("Заказов с суммой >= 1000: " + count);
      System.out.println("Результат записан в " + output);

      // Нерекурсивно выводим файлы .txt в папке варианта.
      System.out.println("Файлы .txt в " + folder + ":");
      for (Path file : FileUtils.listTextFiles(folder)) {
        System.out.println("  " + file.getFileName());
      }
    } catch (IOException exception) {
      System.err.println("Ошибка работы с файлом: " + exception.getMessage());
    }
  }
}
