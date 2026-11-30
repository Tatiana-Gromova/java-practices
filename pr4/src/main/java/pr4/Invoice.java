package pr4;

public class Invoice extends Document {
  private long sum;

  // Конструктор счета
  public Invoice(String title, String author, long sum) {
    super(title, author);
    if (sum < 0) {
      throw new IllegalArgumentException("Сумма не может быть отрицательной.");
    }
    this.sum = sum;
  }

  // Переопределяем метод печати для счета
  @Override
  public void print() {
    System.out.println("Печать счета");
    info();
    long rubles = sum / 100;
    long kopecks = sum % 100;
    System.out.println("Сумма: " + rubles + "," + String.format("%02d", kopecks) + " руб.");
    System.out.println();
  }
}
