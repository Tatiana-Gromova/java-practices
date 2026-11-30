package pr6;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {

    // Проверяем, включён ли режим подробного вывода ошибок.
    boolean debug = args.length > 0 && "--debug".equals(args[0]);

    // Создаём банковский счёт с начальным балансом 100 рублей.
    // Суммы хранятся в копейках.
    Account account = new Account(100_00);

    // Открываем ввод с клавиатуры и файл журнала.
    // try-with-resources автоматически закрывает ресурсы.
    try (Scanner scanner = new Scanner(System.in);
         var log = Files.newBufferedWriter(
                 Path.of("log.txt"),
                 StandardCharsets.UTF_8,
                 StandardOpenOption.CREATE,
                 StandardOpenOption.APPEND)) {

      // Цикл меню продолжается, пока пользователь не выберет exit.
      while (true) {
        System.out.println("\nБаланс: " + formatAmount(account.getBalance()) + " руб.");
        System.out.println("Команды: deposit, withdraw, exit");
        System.out.print("Команда: ");

        // Если ввод завершился, выходим из цикла.
        if (!scanner.hasNextLine()) {
          break;
        }

        // Считываем команду, убираем пробелы и приводим к нижнему регистру.
        String command = scanner.nextLine().trim().toLowerCase(java.util.Locale.ROOT);

        if (command.equals("exit")) {
          System.out.println("Завершение программы");
          break;
        }

        // Неизвестную команду пропускаем и снова показываем меню.
        if (!command.equals("deposit") && !command.equals("withdraw")) {
          System.out.println("Неизвестная команда");
          continue;
        }

        System.out.print("Сумма в рублях: ");
        if (!scanner.hasNextLine()) {
          break;
        }
        String input = scanner.nextLine();

        try {
          // Преобразуем введённые рубли в целое число копеек.
          long amount = AmountParser.parseAmount(input);

          // Выполняем пополнение или снятие денег.
          if (command.equals("deposit")) {
            account.deposit(amount);
          } else {
            account.withdraw(amount);
          }

          // Записываем в файл только успешно выполненные операции.
          log.write(command + " " + formatAmount(amount) + " руб. Баланс: "
                  + formatAmount(account.getBalance()) + " руб.\n");
          log.flush();

          System.out.println("Операция выполнена");

          // Перехватываем ошибки недостатка средств и неверной суммы.
        } catch (InsufficientFundsException | IllegalArgumentException exception) {
          System.out.println("Ошибка: " + exception.getMessage());

          // В режиме debug дополнительно выводим stack trace.
          if (debug) {
            StringWriter trace = new StringWriter();
            exception.printStackTrace(new PrintWriter(trace));
            System.out.println(trace);
          }
        }
      }

      // Обрабатываем ошибки открытия или записи файла журнала.
    } catch (IOException exception) {
      System.err.println("Ошибка работы с файлом log.txt: " + exception.getMessage());

      if (debug) {
        exception.printStackTrace();
      }
    }
  }

  // Переводим копейки в строку с рублями и двумя знаками после точки.
  private static String formatAmount(long kopecks) {
    return java.math.BigDecimal.valueOf(kopecks, 2).toPlainString();
  }
}
