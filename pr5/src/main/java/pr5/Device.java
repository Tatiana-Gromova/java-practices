package pr5;

// Общий абстрактный класс для всех устройств.
public abstract class Device {
  protected String name;
  protected double power;
  protected double hours;

  public Device(String name, double power, double hours) {
    this.name = name;
    this.power = power;
    this.hours = hours;
  }

  public String getName() {
    return name;
  }

  // Каждый тип устройства по-своему рассчитывает расход энергии (Вт·ч).
  public abstract double energyUse();
}
