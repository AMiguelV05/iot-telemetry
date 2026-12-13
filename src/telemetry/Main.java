package telemetry;

public class Main {

    public static void main(String[] args) {
        TemperatureSensor temperature = new TemperatureSensor("tmp-01", "garage");
        HumiditySensor humidity = new HumiditySensor("humidity-01", "kitchen");
        LightSensor lightSensor = new LightSensor("light-01", "living-room");


        for (int i = 0; i < 10; i++) {
            Reading temperatureReading = temperature.read();
            Reading humidityReading = humidity.read();

            System.out.println("---LIGHT SENSOR---");
            System.out.println(lightSensor.read());

            System.out.println("---TEMPERATURE SENSOR---");
            System.out.println(temperatureReading);
            System.out.println("Alert: " + temperature.isAlert(temperatureReading));

            System.out.println("---HUMIDITY SENSOR---");
            System.out.println(humidityReading);
            System.out.println("Alert: " + humidity.isAlert(humidityReading));
        }
    }
}
