package pr5;

@FunctionalInterface
public interface Selection {
  // Проверка устройства по условию.
  boolean test(Device device);
}
