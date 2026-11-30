package pr5;

public class Main {
  public static void main(String[] args) {
    // Три наследника абстрактного класса в массиве базового типа.
    Device[] devices = {
      new Lamp("Лампа", 10, 5),
      new Motor("Двигатель", 100, 2, 0.8),
      new Sensor("Датчик", 5, 10, 0.2)
    };
    DeviceService service = new DeviceService(devices);

    // Первый вариант Calculation: анонимный класс.
    Calculation basic =
        new Calculation() {
          @Override
          public double calculate(Device device) {
            return device.energyUse();
          }
        };

    // Второй вариант Calculation: лямбда (расчёт с запасом 10%).
    Calculation withReserve = device -> device.energyUse() * 1.1;
    System.out.printf("Общая энергия: %.2f Вт·ч%n", service.totalEnergy(basic));
    System.out.printf("С запасом 10%%: %.2f Вт·ч%n", service.totalEnergy(withReserve));

    // Две лямбды Selection с разными порогами.
    double firstLimit = 40;
    double secondLimit = 100;
    Selection aboveFirst = device -> device.energyUse() > firstLimit;
    Selection aboveSecond = device -> device.energyUse() > secondLimit;
    service.printSelected(aboveFirst, firstLimit);
    service.printSelected(aboveSecond, secondLimit);

    // Ссылка на метод сервиса вместо отдельной лямбды.
    Runnable report = service::printReport;
    report.run();

    // Вызов default-метода одного из интерфейсов.
    Switchable switchable = (Switchable) devices[0];
    System.out.println(switchable.switchInfo());
  }
}
