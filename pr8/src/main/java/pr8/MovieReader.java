package pr8;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class MovieReader {
  private MovieReader() {}

  // Читаем файл UTF-8 в List<Movie>, пропуская некорректные строки.
  public static List<Movie> read(Path path) throws IOException {
    List<Movie> movies = new ArrayList<>();
    List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);

    for (int i = 0; i < lines.size(); i++) {
      String line = lines.get(i).trim();
      if (line.isEmpty()) {
        continue;
      }
      try {
        // split разделяет строку на четыре поля, включая пустые.
        String[] parts = line.split(";", -1);
        if (parts.length != 4) {
          throw new IllegalArgumentException("Ожидается четыре поля");
        }
        String title = parts[0].trim();
        String genre = parts[1].trim();
        int year = Integer.parseInt(parts[2].trim());
        double rating = Double.parseDouble(parts[3].trim().replace(',', '.'));
        movies.add(new Movie(title, genre, year, rating));
      // Сообщаем о повреждённой строке и продолжаем цикл.
      } catch (IllegalArgumentException exception) {
        System.err.println("Пропущена строка " + (i + 1) + ": " + exception.getMessage());
      }
    }
    return movies;
  }
}
