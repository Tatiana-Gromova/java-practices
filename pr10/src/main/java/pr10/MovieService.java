package pr10;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public final class MovieService {
  private MovieService() {}

  // Stream: фильтруем рейтинг >= 8, берём названия и сортируем по алфавиту.
  public static List<String> filteredTitles(List<Movie> movies) {
    return movies.stream()
        .filter(movie -> movie.getRating() >= 8)
        .map(Movie::getTitle)
        .sorted()
        .toList();
  }

  // конвейер считает количество, сумму и среднее
  public static DoubleSummaryStatistics statistics(List<Movie> movies) {
    return movies.stream().mapToDouble(Movie::getRating).summaryStatistics();
  }

  // Проверяем, есть ли хотя бы один фильм с высоким рейтингом.
  public static boolean anyHighRated(List<Movie> movies) {
    return movies.stream().anyMatch(movie -> movie.getRating() >= 9);
  }

  // Проверяем, все ли фильмы имеют допустимый рейтинг.
  public static boolean allRatingsValid(List<Movie> movies) {
    return movies.stream().allMatch(movie -> movie.getRating() >= 0 && movie.getRating() <= 10);
  }

  // groupingBy создаёт Map: жанр -> список фильмов этого жанра.
  public static Map<String, List<Movie>> groupByGenre(List<Movie> movies) {
    return movies.stream().collect(Collectors.groupingBy(Movie::getGenre));
  }

  // max возвращает Optional: фильм может отсутствовать, если список пуст.
  public static Optional<Movie> findBest(List<Movie> movies) {
    return movies.stream().max(Comparator.comparingDouble(Movie::getRating));
  }
}
