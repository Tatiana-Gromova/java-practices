package pr10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MovieTest {

  // Проверяем создание фильма из строки текстового файла
  @Test
  void readsMovieLine() {
    Movie movie = Movie.fromLine("Титаник;Мелодрама;1997;9.0");
    assertEquals("Титаник", movie.getTitle());
    assertEquals(9.0, movie.getRating());
  }

  // Проверяем исключение при неправильном формате строки
  @Test
  void rejectsBadLine() {
    assertThrows(IllegalArgumentException.class, () -> Movie.fromLine("Плохая строка"));
  }
}
