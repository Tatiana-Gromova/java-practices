package pr4;

public class Main {
  public static void main(String[] args) {
    // Создаем пять документов разных типов
    Document[] documents = {
      new Report("Отчет по практике", "Иванов", 15),
      new Invoice("Счет №101", "Петров", 250050),
      new Contract("Договор поставки", "Сидоров", 2),
      new Report("Отчет по проекту", "Кузнецов", 20),
      new Invoice("Счет №102", "Смирнов", 430000)
    };

    // Перебираем массив и вызываем метод print()
    // Для каждого объекта выполняется его собственная версия метода
    for (Document document : documents) {
      document.print();
    }

    // Отдельно обрабатываем документы типа Report
    System.out.println("Обработка отчетов:");
    for (Document document : documents) {
      processDocument(document);
    }
  }

  // Метод проверяет, является ли документ отчетом
  public static void processDocument(Document document) {
    if (document instanceof Report report) {
      System.out.println("Найден отчет: " + report.title);
      System.out.println();
    }
  }
}
