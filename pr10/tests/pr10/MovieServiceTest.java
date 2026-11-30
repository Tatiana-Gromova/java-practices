package pr10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class MovieServiceTest {
  private final List<Movie> movies = List.of(
      new Movie("Шрек", "Анимация", 2001, 9.1),
      new Movie("Титаник", "Мелодрама", 1997, 9.0),
      new Movie("Фильм", "Драма", 2005, 7.0));

  // Проверяем фильтрацию по рейтингу и сортировку названий через Stream API
  @Test
  void filtersAndSorts() {
    assertEquals(List.of("Титаник", "Шрек"), MovieService.filteredTitles(movies));
  }

  // Проверяем подсчёт количества фильмов и группировку по жанрам
  @Test
  void countsAndGroups() {
    assertEquals(3, MovieService.statistics(movies).getCount());
    assertEquals(1, MovieService.groupByGenre(movies).get("Анимация").size());
  }

  // Проверяем поиск лучшего фильма и пустой Optional
  @Test
  void bestAndEmpty() {
    assertEquals("Шрек", MovieService.findBest(movies).orElseThrow().getTitle());
    assertTrue(MovieService.findBest(List.of()).isEmpty());
  }
}
