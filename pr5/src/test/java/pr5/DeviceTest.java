package pr5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeviceTest {
  @Test
  void lampEnergy() {
    assertEquals(50, new Lamp("Лампа", 10, 5).energyUse(), 0.001);
  }

  @Test
  void motorEnergy() {
    assertEquals(160, new Motor("Мотор", 100, 2, 0.8).energyUse(), 0.001);
  }

  @Test
  void sensorEnergy() {
    assertEquals(10, new Sensor("Датчик", 5, 10, 0.2).energyUse(), 0.001);
  }

  @Test
  void interfacesWork() {
    Lamp lamp = new Lamp("Лампа", 10, 5);
    assertEquals("Лампа выключена", lamp.diagnose());
    lamp.turnOn();
    assertEquals("Лампа включена", lamp.diagnose());
    lamp.turnOff();
    assertEquals("Лампа выключена", lamp.diagnose());
    assertTrue(lamp.switchInfo().contains("включение"));
  }

  @Test
  void serviceCalculatesTwoWays() {
    DeviceService service =
        new DeviceService(
            new Device[] {new Lamp("Лампа", 10, 5), new Sensor("Датчик", 5, 10, 0.2)});
    Calculation basic =
        new Calculation() {
          @Override
          public double calculate(Device device) {
            return device.energyUse();
          }
        };
    Calculation reserve = device -> device.energyUse() * 1.1;
    assertEquals(60, service.totalEnergy(basic), 0.001);
    assertEquals(66, service.totalEnergy(reserve), 0.001);
  }

  @Test
  void serviceSelectsDevices() {
    DeviceService service =
        new DeviceService(
            new Device[] {
              new Lamp("Лампа", 10, 5),
              new Motor("Мотор", 100, 2, 0.8),
              new Sensor("Датчик", 5, 10, 0.2)
            });
    double firstLimit = 40;
    double secondLimit = 100;
    Selection aboveFirst = device -> device.energyUse() > firstLimit;
    Selection aboveSecond = device -> device.energyUse() > secondLimit;
    assertEquals(2, service.countSelected(aboveFirst));
    assertEquals(1, service.countSelected(aboveSecond));
  }

  @Test
  void selectionRejectsSmallEnergy() {
    double limit = 40;
    Selection aboveLimit = device -> device.energyUse() > limit;
    assertFalse(aboveLimit.test(new Sensor("Датчик", 5, 10, 0.2)));
  }
}
