package pr9;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class FileUtilsTest {
  // JUnit создаёт временную папку для тестовых файлов
  @TempDir Path folder;

  // Проверяем правильность подсчёта слов и символов
  @Test
  void countsWordsAndCharacters() {
    List<String> lines = List.of("один два", "три", "");
    assertEquals(3, FileUtils.countWords(lines));
    assertEquals(11, FileUtils.countCharacters(lines));
  }

  // Проверяем копирование, существование файла и ошибку при его отсутствии
  @Test
  void copiesFileAndChecksExistence() throws Exception {
    Path source = folder.resolve("orders.txt");
    Path target = folder.resolve("copy.txt");
    Files.writeString(source, "Заказ", StandardCharsets.UTF_8);
    assertTrue(FileUtils.copy(source, target));
    assertFalse(FileUtils.copy(source, target));
    assertEquals("Заказ", Files.readString(target, StandardCharsets.UTF_8));
    assertThrows(NoSuchFileException.class,
        () -> FileUtils.copy(folder.resolve("missing.txt"), target));
  }

  // Проверяем отбор заказов с суммой не меньше 1000
  @Test
  void filtersOrders() throws Exception {
    Path input = folder.resolve("orders.txt");
    Path output = folder.resolve("output.txt");
    Files.write(input, List.of("1;Анна;999", "2;Борис;1000", "3;Вера;1500"),
        StandardCharsets.UTF_8);
    assertEquals(2, FileUtils.filterOrders(input, output));
    assertEquals(List.of("2;Борис;1000", "3;Вера;1500"),
        Files.readAllLines(output, StandardCharsets.UTF_8));
  }

  // Проверяем поиск только .txt файлов без обхода вложенных папок
  @Test
  void listsOnlyTextFilesWithoutSubfolders() throws Exception {
    Files.writeString(folder.resolve("one.txt"), "1");
    Files.writeString(folder.resolve("two.csv"), "2");
    Path subfolder = Files.createDirectory(folder.resolve("sub"));
    Files.writeString(subfolder.resolve("nested.txt"), "3");
    assertEquals(1, FileUtils.listTextFiles(folder).size());
  }
}
