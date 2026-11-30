package pr4;

public class Document {
  // Общие поля для всех документов
  protected String title;
  protected String author;

  // Конструктор базового класса
  public Document(String title, String author) {
    this.title = title;
    this.author = author;
  }

  // Вывод общей информации о документе
  public final void info() {
    System.out.println("Название: " + title);
    System.out.println("Автор: " + author);
  }

  // Метод поведения, который наследники будут переопределять
  public void print() {
    System.out.println("Печать документа: " + title);
  }
}
