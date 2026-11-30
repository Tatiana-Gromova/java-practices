package pr10;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.Period;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Stream;

public class Main {
  public static void main(String[] args) {
    Path file = Path.of(args.length > 0 ? args[0] : "data/movies.txt");
    List<Movie> movies;

    // Files.lines читает файл как Stream строк. Ресурс закрывается автоматически.
    try (Stream<String> lines = Files.lines(file, StandardCharsets.UTF_8)) {
      movies = lines.filter(line -> !line.isBlank()).map(Movie::fromLine).toList();
    } catch (IOException | IllegalArgumentException exception) {
      System.err.println("Ошибка файла: " + exception.getMessage());
      return;
    }

    System.out.println("ПР № 10. Stream API. Вариант 6 – Фильмы");
    System.out.println("Прочитано фильмов: " + movies.size());

    System.out.println("\nРейтинг >= 8, названия по алфавиту:");
    MovieService.filteredTitles(movies).forEach(System.out::println);

    DoubleSummaryStatistics stats = MovieService.statistics(movies);
    System.out.printf(java.util.Locale.ROOT,
        "\nКоличество: %d, сумма рейтингов: %.1f, средний рейтинг: %.2f%n",
        stats.getCount(), stats.getSum(), stats.getAverage());
    System.out.println("Есть рейтинг >= 9: " + MovieService.anyHighRated(movies));
    System.out.println("Все рейтинги от 0 до 10: " + MovieService.allRatingsValid(movies));

    System.out.println("\nГруппировка по жанрам:");
    Map<String, List<Movie>> groups = MovieService.groupByGenre(movies);
    groups.forEach((genre, list) -> System.out.println(genre + ": " + list.size() + " фильм(ов)"));

    System.out.println("\nСколько лет фильмам:");
    movies.stream().map(movie -> movie.getTitle() + " – "
        + Period.between(LocalDate.of(movie.getYear(), 1, 1), LocalDate.now()).getYears()
        + " лет")
        .forEach(System.out::println);

    // Проверяем Optional на непустом и пустом списках.
    showBest("Исходный список", MovieService.findBest(movies));
    showBest("Пустой список", MovieService.findBest(List.of()));
  }

  private static void showBest(String label, Optional<Movie> best) {
    System.out.println("\nOptional – " + label);

    // Optional.map преобразует найденный Movie в строку, orElse заменяет пустоту.
    String report = best.map(movie -> movie.getTitle() + " – " + movie.getRating())
        .orElse("Нет данных");
    System.out.println("map + orElse: " + report);

    try {
      // orElseThrow требует результат и выбрасывает исключение при пустом Optional.
      Movie movie = best.orElseThrow(
          () -> new NoSuchElementException("Нет данных для выбора лучшего фильма"));
      System.out.println("orElseThrow: " + movie.getTitle() + " – " + movie.getRating());
    } catch (NoSuchElementException exception) {
      System.out.println("orElseThrow: " + exception.getClass().getSimpleName()
          + ": " + exception.getMessage());
    }
  }
}
