package pr5;

// Лампа: потребление зависит от мощности и времени работы.
public class Lamp extends Device implements Switchable, Diagnosable {
  private boolean on;

  public Lamp(String name, double power, double hours) {
    super(name, power, hours);
  }

  @Override
  public double energyUse() {
    return power * hours;
  }

  @Override
  public void turnOn() {
    on = true;
  }

  @Override
  public void turnOff() {
    on = false;
  }

  @Override
  public String diagnose() {
    return on ? "Лампа включена" : "Лампа выключена";
  }
}
