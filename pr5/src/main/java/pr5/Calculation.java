package pr5;

@FunctionalInterface
public interface Calculation {
  // Вычисление по объекту базового класса.
  double calculate(Device device);
}
