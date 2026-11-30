package pr5;

// Интерфейс для устройств, которые можно включать и выключать.
public interface Switchable {
  void turnOn();

  void turnOff();

  // Метод по умолчанию доступен всем реализующим классам.
  default String switchInfo() {
    return "Устройство поддерживает включение и выключение";
  }
}
