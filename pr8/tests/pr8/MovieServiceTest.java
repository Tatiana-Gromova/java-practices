package pr8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import org.junit.jupiter.api.Test;

class MovieServiceTest {
  private final List<Movie> movies = List.of(
      new Movie("A", "Драма", 2000, 9.1),
      new Movie("B", "Комедия", 2001, 7.5),
      new Movie("A", "Драма", 2002, 8.1),
      new Movie("C", "Драма", 2003, 9.4));

  // Проверяем группировку фильмов по жанрам через Map
  @Test
  void groupsByGenre() {
    Map<String, List<Movie>> groups = MovieService.groupByGenre(movies);
    assertEquals(3, groups.get("Драма").size());
    assertEquals(1, groups.get("Комедия").size());
  }

  // Проверяем количество уникальных названий в Set
  @Test
  void countsUniqueTitles() {
    assertEquals(3, MovieService.uniqueTitles(movies).size());
  }

  // Проверяем сортировку топ-3 по убыванию рейтинга
  @Test
  void sortsTopThreeDescending() {
    Comparator<Movie> byRating = Comparator.comparingDouble(Movie::getRating).reversed();
    List<Movie> top = MovieService.topThree(movies, byRating);
    assertEquals(List.of("C", "A", "A"), List.of(
        top.get(0).getTitle(), top.get(1).getTitle(), top.get(2).getTitle()));
  }

  // Проверяем отбор по двум порогам через Predicate
  @Test
  void filtersForTwoThresholds() {
    Predicate<Movie> aboveNine = movie -> movie.getRating() > 9.0;
    Predicate<Movie> aboveTen = movie -> movie.getRating() > 10.0;
    assertEquals(2, MovieService.filter(movies, aboveNine).size());
    assertTrue(MovieService.filter(movies, aboveTen).isEmpty());
  }

  // Проверяем сумму рейтингов полного, выбранного и пустого списков
  @Test
  void sumsAllSelectedAndEmpty() {
    Calculation<Movie> rating = Movie::getRating;
    assertEquals(34.1, MovieService.sum(movies, rating), 0.000001);
    assertEquals(18.5, MovieService.sum(
        MovieService.filter(movies, movie -> movie.getRating() > 9.0), rating), 0.000001);
    assertEquals(0, MovieService.sum(List.<Movie>of(), rating), 0.000001);
  }

  // Проверяем, что Set удаляет повторяющиеся названия
  @Test
  void uniqueTitlesRemoveDuplicates() {
    List<Movie> repeated = List.of(
        new Movie("Один дома", "Комедия", 1990, 8.8),
        new Movie("Один дома", "Комедия", 1990, 8.8));
    assertEquals(2, repeated.size());
    assertEquals(1, MovieService.uniqueTitles(repeated).size());
  }

  // Проверяем работу топ-3, если в списке меньше трёх фильмов
  @Test
  void topThreeHandlesShortList() {
    List<Movie> top = MovieService.topThree(List.of(movies.get(0)),
        Comparator.comparingDouble(Movie::getRating).reversed());
    assertEquals(1, top.size());
  }
}
