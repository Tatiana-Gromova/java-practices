package pr6;

// Проверяемое исключение: денег на счете недостаточно.
public class InsufficientFundsException extends Exception {
  public InsufficientFundsException(String message) {
    super(message);
  }
}
