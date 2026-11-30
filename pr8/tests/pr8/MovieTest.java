package pr8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MovieTest {

  // Проверяем правильность сохранения всех полей фильма
  @Test
  void storesFields() {
    Movie movie = new Movie("Один дома", "Комедия", 1990, 8.8);
    assertEquals("Один дома", movie.getTitle());
    assertEquals("Комедия", movie.getGenre());
    assertEquals(1990, movie.getYear());
    assertEquals(8.8, movie.getRating(), 0.000001);
  }

  // Проверяем, что рейтинг больше 10 вызывает исключение
  @Test
  void rejectsInvalidRating() {
    assertThrows(IllegalArgumentException.class, () -> new Movie("Фильм", "Драма", 2001, 11.0));
  }
}
