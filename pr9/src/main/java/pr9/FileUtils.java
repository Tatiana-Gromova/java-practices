package pr9;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class FileUtils {
  private FileUtils() {}

  // Копируем файл только при наличии источника; существующую копию не заменяем.
  public static boolean copy(Path source, Path destination) throws IOException {
    if (!Files.isRegularFile(source)) {
      throw new NoSuchFileException(source.toString());
    }
    if (Files.exists(destination)) {
      return false;
    }
    Files.copy(source, destination);
    return true;
  }

  public static List<String> readLines(Path file) throws IOException {
    return Files.readAllLines(file, StandardCharsets.UTF_8);
  }

  // Считаем слова, разделённые пробелами; пустые строки не учитываем.
  public static int countWords(List<String> lines) {
    int count = 0;
    for (String line : lines) {
      String text = line.trim();
      if (!text.isEmpty()) {
        count += text.split("\\s+").length;
      }
    }
    return count;
  }

  // Считаем символы самих строк, без символов перевода строки.
  public static int countCharacters(List<String> lines) {
    int count = 0;
    for (String line : lines) {
      count += line.length();
    }
    return count;
  }

  // Отбираем строки формата «номер;покупатель;сумма» по сумме >= 1000.
  public static int filterOrders(Path input, Path output) throws IOException {
    List<String> result = new ArrayList<>();
    List<String> lines = readLines(input);
    for (int i = 0; i < lines.size(); i++) {
      String line = lines.get(i);
      String[] parts = line.split(";", -1);
      try {
        if (parts.length != 3 || parts[0].isBlank() || parts[1].isBlank()) {
          throw new IllegalArgumentException("ожидаются номер;покупатель;сумма");
        }
        long amount = Long.parseLong(parts[2].trim());
        if (amount >= 1000) {
          result.add(line);
        }
      } catch (IllegalArgumentException exception) {
        System.err.println("Пропущена строка " + (i + 1) + ": " + exception.getMessage());
      }
    }
    Files.write(output, result, StandardCharsets.UTF_8);
    return result.size();
  }

  // DirectoryStream просматривает только текущую папку, без вложенных папок.
  public static List<Path> listTextFiles(Path folder) throws IOException {
    List<Path> result = new ArrayList<>();
    try (DirectoryStream<Path> entries = Files.newDirectoryStream(folder, "*.txt")) {
      for (Path entry : entries) {
        if (Files.isRegularFile(entry)) {
          result.add(entry);
        }
      }
    }
    result.sort(Path::compareTo);
    return result;
  }
}
