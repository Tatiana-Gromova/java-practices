package pr5;

// Сервис хранит массив устройств и формирует отчёт.
public class DeviceService {
  private Device[] devices;

  public DeviceService(Device[] devices) {
    this.devices = devices;
  }

  // Работа с функциональным интерфейсом Calculation.
  public double totalEnergy(Calculation calculation) {
    double total = 0;
    for (Device device : devices) {
      total += calculation.calculate(device);
    }
    return total;
  }

  // Работа с функциональным интерфейсом Selection.
  public int countSelected(Selection selection) {
    int count = 0;
    for (Device device : devices) {
      if (selection.test(device)) {
        count++;
      }
    }
    return count;
  }

  // Печатаем устройства, прошедшие условие отбора.
  public void printSelected(Selection selection, double limit) {
    System.out.println("Устройства с расходом больше " + limit + " Вт·ч:");
    for (Device device : devices) {
      if (selection.test(device)) {
        System.out.println(device.getName());
      }
    }
  }

  // Метод без параметров для ссылки через Runnable.
  public void printReport() {
    System.out.println("Отчёт об устройствах:");
    for (Device device : devices) {
      System.out.printf("%s: %.2f Вт·ч%n", device.getName(), device.energyUse());

      // Полиморфная работа через интерфейсы.
      if (device instanceof Switchable switchable) {
        switchable.turnOn();
      }
      if (device instanceof Diagnosable diagnosable) {
        System.out.println(diagnosable.diagnose());
      }
    }
  }
}
