package pr8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

public final class MovieService {
  private MovieService() {}

  // Группируем фильмы по жанрам: жанр — ключ, список — значение.
  public static Map<String, List<Movie>> groupByGenre(List<Movie> movies) {
    Map<String, List<Movie>> groups = new LinkedHashMap<>();
    for (Movie movie : movies) {
      String genre = movie.getGenre();
      // computeIfAbsent создаёт список при первом появлении жанра.
      groups.computeIfAbsent(genre, (String key) -> new ArrayList<>()).add(movie);
    }
    return groups;
  }

  // LinkedHashSet убирает повторы и сохраняет порядок.
  public static Set<String> uniqueTitles(List<Movie> movies) {
    Set<String> titles = new LinkedHashSet<>();
    for (Movie movie : movies) {
      titles.add(movie.getTitle());
    }
    return titles;
  }

  // Predicate.test() выбирает фильмы, соответствующие условию.
  public static List<Movie> filter(List<Movie> movies, Predicate<Movie> condition) {
    List<Movie> result = new ArrayList<>();
    for (Movie movie : movies) {
      if (condition.test(movie)) {
        result.add(movie);
      }
    }
    return result;
  }

  // Сортируем копию списка, чтобы не менять исходный порядок.
  public static List<Movie> topThree(List<Movie> movies, Comparator<Movie> comparator) {
    List<Movie> sorted = new ArrayList<>(movies);
    sorted.sort(comparator);
    return new ArrayList<>(sorted.subList(0, Math.min(3, sorted.size())));
  }

  // Calculation<T> возвращает числовое значение каждого объекта.
  public static <T> double sum(List<T> values, Calculation<T> calculation) {
    double result = 0;
    for (T value : values) {
      result += calculation.calculate(value);
    }
    return result;
  }
}
