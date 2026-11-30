package pr8;

// Функциональный интерфейс с одним абстрактным методом
@FunctionalInterface
public interface Calculation<T> {
  double calculate(T value);
}
