package pr8;

// Модель фильма с названием, жанром, годом и рейтингом.
public class Movie {
  private final String title;
  private final String genre;
  private final int year;
  private final double rating;

  // Конструктор проверяет значения перед сохранением.
  public Movie(String title, String genre, int year, double rating) {
    if (title == null || title.isBlank() || genre == null || genre.isBlank()) {
      throw new IllegalArgumentException("Название и жанр не должны быть пустыми");
    }
    if (year < 1888 || year > 2027 || !Double.isFinite(rating) || rating < 0 || rating > 10) {
      throw new IllegalArgumentException("Неверный год или рейтинг фильма");
    }
    this.title = title;
    this.genre = genre;
    this.year = year;
    this.rating = rating;
  }

  public String getTitle() {
    return title;
  }

  public String getGenre() {
    return genre;
  }

  public int getYear() {
    return year;
  }

  public double getRating() {
    return rating;
  }
}
