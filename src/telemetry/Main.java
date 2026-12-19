package telemetry;

public class Main {

    public static void main(String[] args) {
        Sensor temperatureSensor = new TemperatureSensor("tmp-01", "kitchen");
        Sensor humiditySensor = new HumiditySensor("hdt-01", "elevator");
        Sensor lightSensor = new LightSensor("lgt-01", "greenhouse");
        int ROUNDS = 5;

        Esp32 esp32 = new Esp32("AA:BB:CC:DD:EE:FF", new Sensor[]{temperatureSensor, humiditySensor, lightSensor});
        Sensor[] sensors = esp32.getSensors();

        for (int i = 0; i < 6; i++) {
        for (int i = 0; i < ROUNDS; i++) {
            Reading[] readings = esp32.readAll();
            System.out.printf("%nRun [%d]%n%n", i + 1);
            for (int j = 0; j < readings.length; j++) {
                Sensor actualSensor = esp32.getSensors()[j];
                Reading reading = readings[j];
                System.out.printf("Sensor %s on %s, reading: [%.1f %s]%n", reading.sensorId(), actualSensor.getLocation(),
                        reading.value(), actualSensor.getUnit().getSymbol());
                if (actualSensor instanceof Alertable alertSensor) {
                    System.out.println("Alert: " + alertSensor.isAlert(reading));
                }
            }
        }
    }
}
