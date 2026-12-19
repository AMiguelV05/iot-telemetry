package telemetry;

public class Main {

    public static void main(String[] args) {
        Sensor temperatureSensor = new TemperatureSensor("tmp-01", "kitchen");
        Sensor humiditySensor = new HumiditySensor("hdt-01", "elevator");
        Sensor lightSensor = new LightSensor("lgt-01", "greenhouse");
        int rounds = 5;

        Esp32 esp32 = new Esp32("AA:BB:CC:DD:EE:FF", new Sensor[]{temperatureSensor, humiditySensor, lightSensor});
        Sensor[] sensors = esp32.getSensors();

        System.out.println("Readings from board: " + esp32.getMacAddress());
        for (int i = 0; i < rounds; i++) {
            Reading[] readings = esp32.readAll();
            System.out.printf("%nRun [%d]%n%n", i + 1);
            for (int j = 0; j < readings.length; j++) {
                Sensor currentSensor = sensors[j];
                Reading reading = readings[j];
                System.out.printf("Sensor %s [%s], reading: [%.1f %s]%n", reading.sensorId(), currentSensor.getLocation(),
                        reading.value(), currentSensor.getUnit().getSymbol());
                if (currentSensor instanceof Alertable alertSensor && alertSensor.isAlert(reading)) {
                    System.out.printf("ALERT: Sensor %s at %s reading %.1f %s%n", currentSensor.getId(),
                            currentSensor.getLocation(), reading.value(), currentSensor.getUnit().getSymbol());
                }
            }
        }
    }
}
