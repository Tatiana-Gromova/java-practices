package pr5;

// Датчик работает только часть времени (коэффициент активности).
public class Sensor extends Device implements Switchable, Diagnosable {
  private double activity;
  private boolean on;

  public Sensor(String name, double power, double hours, double activity) {
    super(name, power, hours);
    this.activity = activity;
  }

  @Override
  public double energyUse() {
    return power * hours * activity;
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
    return on ? "Датчик включён" : "Датчик выключен";
  }
}
