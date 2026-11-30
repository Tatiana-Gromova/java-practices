package pr5;

// Двигатель: коэффициент нагрузки учитывается при расчёте энергии.
public class Motor extends Device implements Switchable, Diagnosable {
  private double load;
  private boolean on;

  public Motor(String name, double power, double hours, double load) {
    super(name, power, hours);
    this.load = load;
  }

  @Override
  public double energyUse() {
    return power * hours * load;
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
    return on ? "Двигатель включён" : "Двигатель выключен";
  }
}
