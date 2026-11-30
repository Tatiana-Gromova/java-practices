package pr8;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class MovieReaderTest {
  @TempDir Path directory;

  // Проверяем чтение правильной строки и пропуск ошибочных
  @Test
  void skipsInvalidRows() throws IOException {
    Path file = directory.resolve("movies.txt");
    Files.writeString(file, "Один дома;Комедия;1990;8.5\nОшибка;Строка\n"
        + "Фильм 2;Ужасы;2022;не число\n", StandardCharsets.UTF_8);
    List<Movie> movies = MovieReader.read(file);
    assertEquals(1, movies.size());
    assertEquals("Один дома", movies.get(0).getTitle());
  }

  // Проверяем, что пустые строки не добавляются в списо
  @Test
  void skipsEmptyRows() throws IOException {
    Path file = directory.resolve("movies.txt");
    Files.writeString(file, "\nОдин дома;Комедия;1990;8.5\n\n", StandardCharsets.UTF_8);
    assertEquals(1, MovieReader.read(file).size());
  }

  // Проверяем возможность ввода рейтинга с запятой
  @Test
  void readsCommaDecimalRating() throws IOException {
    Path file = directory.resolve("movies.txt");
    Files.writeString(file, "Один дома;Комедия;1990;8,5\n", StandardCharsets.UTF_8);
    assertEquals(8.5, MovieReader.read(file).get(0).getRating(), 0.000001);
  }
}
