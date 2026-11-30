package pr10;

public class Movie {
  private final String title;
  private final String genre;
  private final int year;
  private final double rating;

  public Movie(String title, String genre, int year, double rating) {
    if (title == null || title.isBlank() || genre == null || genre.isBlank()
        || year < 1888 || year > 2027 || !Double.isFinite(rating)
        || rating < 0 || rating > 10) {
      throw new IllegalArgumentException("Неверные данные фильма");
    }
    this.title = title;
    this.genre = genre;
    this.year = year;
    this.rating = rating;
  }

  // Создаём фильм из одной строки: название;жанр;год;рейтинг.
  public static Movie fromLine(String line) {
    String[] parts = line.split(";", -1);
    if (parts.length != 4) {
      throw new IllegalArgumentException("Нужно четыре поля: " + line);
    }
    return new Movie(parts[0].trim(), parts[1].trim(),
        Integer.parseInt(parts[2].trim()),
        Double.parseDouble(parts[3].trim().replace(',', '.')));
  }

  public String getTitle() { return title; }
  public String getGenre() { return genre; }
  public int getYear() { return year; }
  public double getRating() { return rating; }
}
