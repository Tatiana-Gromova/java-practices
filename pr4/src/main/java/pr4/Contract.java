package pr4;

public class Contract extends Document {
  private int parties;

  // Конструктор договора
  public Contract(String title, String author, int parties) {
    super(title, author);
    this.parties = parties;
  }

  // Переопределяем метод печати для договора
  @Override
  public void print() {
    System.out.println("Печать договора");
    // Выводим общие данные документа
    info();
    // Выводим количество сторон договора
    System.out.println("Количество сторон: " + parties);
    System.out.println();
  }
}
