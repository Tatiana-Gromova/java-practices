package pr6;

// Банковский счет. Все суммы хранятся в копейках.
public class Account {
  private long balance;

  public Account(long initialBalance) {
    if (initialBalance < 0) {
      throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
    }
    balance = initialBalance;
  }

  public long getBalance() {
    return balance;
  }

  // Пополнение счета.
  public void deposit(long amount) {
    if (amount <= 0) {
      throw new IllegalArgumentException("Сумма должна быть положительной");
    }
    try {
      balance = Math.addExact(balance, amount);
    } catch (ArithmeticException exception) {
      // Переполнение суммы обрабатывается как неправильное значение аргумента.
      throw new IllegalArgumentException("Слишком большая сумма", exception);
    }
  }

  // Снятие денег. Исключение обязательно обрабатывается вызывающим кодом.
  public void withdraw(long amount) throws InsufficientFundsException {
    if (amount <= 0) {
      throw new IllegalArgumentException("Сумма должна быть положительной");
    }
    if (amount > balance) {
      throw new InsufficientFundsException("Недостаточно средств на счете");
    }
    balance -= amount;
  }
}
