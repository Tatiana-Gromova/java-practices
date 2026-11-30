package pr4;

public class Report extends Document {
  private int pages;

  // Конструктор передает общие данные родителю
  public Report(String title, String author, int pages) {
    super(title, author);
    this.pages = pages;
  }

  // Переопределяем метод печати для отчета
  @Override
  public void print() {
    System.out.println("Печать отчета");
    info();
    System.out.println("Количество страниц: " + pages);
    System.out.println();
  }
}
