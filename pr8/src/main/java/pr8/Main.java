package pr8;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
  public static void main(String[] args) {
    // Используем переданный путь или файл с 12 фильмами по умолчанию.
    Path file = Path.of(args.length > 0 ? args[0] : "data/movies.txt");
    List<Movie> movies;
    try {
      movies = MovieReader.read(file);
    } catch (IOException exception) {
      System.err.println("Ошибка чтения файла: " + exception.getMessage());
      return;
    }

    System.out.println("ПР № 8. Коллекции. Вариант 6 — Фильмы");
    System.out.println("Прочитано фильмов: " + movies.size());

    // Map связывает жанр со списком фильмов этого жанра.
    Map<String, List<Movie>> groups = MovieService.groupByGenre(movies);
    System.out.println("\nГруппировка по жанрам:");
    // entrySet() перебирает пары: getKey() — жанр, getValue() — фильмы.
    for (Map.Entry<String, List<Movie>> entry : groups.entrySet()) {
      System.out.println(entry.getKey() + " — " + entry.getValue().size() + " фильм(ов)");
      for (Movie movie : entry.getValue()) {
        System.out.println("  " + movie.getTitle() + " (" + movie.getYear() + ")");
      }
    }

    // Set хранит только уникальные названия.
    Set<String> titles = MovieService.uniqueTitles(movies);
    System.out.println("\nЗаписей в List: " + movies.size());
    System.out.println("Уникальных названий в Set: " + titles.size());
    System.out.println("Названия: " + titles);

    // Comparator сортирует по убыванию рейтинга; :: — ссылка на метод.
    Comparator<Movie> byRating = Comparator.comparingDouble(Movie::getRating)
        .reversed().thenComparing(Movie::getTitle);
    System.out.println("\nТоп-3 фильмов по рейтингу:");
    for (Movie movie : MovieService.topThree(movies, byRating)) {
      System.out.println(movie.getTitle() + " — " + movie.getRating());
    }

    // Predicate — условие отбора: проверяется методом test().
    Predicate<Movie> highRating = movie -> movie.getRating() > 9.0;
    Predicate<Movie> aboveTen = movie -> movie.getRating() > 10.0;
    List<Movie> selected = MovieService.filter(movies, highRating);
    List<Movie> empty = MovieService.filter(movies, aboveTen);

    // Function преобразует фильм в строку через apply().
    Function<Movie, String> reportLine = movie -> movie.getTitle()
        + " — рейтинг " + movie.getRating();
    // Consumer выводит строку через accept(); :: — ссылка на метод.
    Consumer<String> print = System.out::println;

    System.out.println("\nРейтинг > 9.0 (" + selected.size() + " фильм(ов)):");
    for (Movie movie : selected) {
      print.accept(reportLine.apply(movie));
    }
    System.out.println("Рейтинг > 10.0 (" + empty.size() + " фильм(ов)):");
    if (empty.isEmpty()) {
      System.out.println("Совпадений нет (пустой результат)");
    }
    for (Movie movie : empty) {
      print.accept(reportLine.apply(movie));
    }

    // Calculation извлекает рейтинг для подсчёта суммы.
    Calculation<Movie> ratingCalculation = movie -> movie.getRating();
    System.out.printf(java.util.Locale.ROOT, "\nСумма рейтингов всех фильмов: %.1f%n",
        MovieService.sum(movies, ratingCalculation));
    System.out.printf(java.util.Locale.ROOT, "Сумма рейтингов выбранных (> 9.0): %.1f%n",
        MovieService.sum(selected, ratingCalculation));
    System.out.printf(java.util.Locale.ROOT, "Сумма рейтингов пустого списка (> 10.0): %.1f%n",
        MovieService.sum(empty, ratingCalculation));
  }
}
