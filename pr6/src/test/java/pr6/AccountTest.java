package pr6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class AccountTest {

  // Проверяем, что пополнение увеличивает баланс.
  @Test
  void depositIncreasesBalance() {
    Account account = new Account(100_00);
    account.deposit(50_00);
    assertEquals(150_00, account.getBalance());
  }

  // Проверяем обработку переполнения типа long.
  // При слишком большой сумме баланс не должен изменяться.
  @Test
  void depositOverflowIsRejected() {
    Account account = new Account(100_00);
    assertThrows(IllegalArgumentException.class, () -> account.deposit(Long.MAX_VALUE));
    assertEquals(100_00, account.getBalance());
  }

  // Проверяем, что снятие уменьшает баланс.
  @Test
  void withdrawDecreasesBalance() throws InsufficientFundsException {
    Account account = new Account(100_00);
    account.withdraw(30_00);
    assertEquals(70_00, account.getBalance());
  }

  // Проверяем собственное исключение при недостатке средств.
  // После неудачного снятия баланс должен остаться прежним.
  @Test
  void insufficientFundsDoesNotChangeBalance() {
    Account account = new Account(100_00);
    assertThrows(InsufficientFundsException.class, () -> account.withdraw(101_00));
    assertEquals(100_00, account.getBalance());
  }

  // Проверяем, что нельзя создать счёт с отрицательным балансом.
  @Test
  void negativeInitialBalanceIsRejected() {
    assertThrows(IllegalArgumentException.class, () -> new Account(-1));
  }

  // Проверяем, что пополнение на ноль запрещено.
  @Test
  void zeroDepositIsRejected() {
    Account account = new Account(0);
    assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
  }

  // Проверяем перевод рублей и копеек в целое число копеек.
  @Test
  void parseRublesAndKopecks() {
    assertEquals(12345, AmountParser.parseAmount("123,45"));
  }

  // Проверяем, что при ошибке ввода сохраняется её исходная причина.
  @Test
  void invalidInputHasCause() {
    IllegalArgumentException exception =
            assertThrows(
                    IllegalArgumentException.class,
                    () -> AmountParser.parseAmount("abc"));
    assertNotNull(exception.getCause());
  }

  // Проверяем запрет суммы с дробными копейками.
  @Test
  void tooManyDecimalPlacesAreRejected() {
    assertThrows(IllegalArgumentException.class, () -> AmountParser.parseAmount("1.234"));
  }
}
