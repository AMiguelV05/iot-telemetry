package telemetry;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Esp32 {
    private final String mac;
    private final Sensor[] sensors;

    public Esp32(String mac, Sensor[] sensors) {
        Sensor[] sensorsCopy = Objects.requireNonNull(sensors, "Sensors array cannot null").clone();
        if (sensorsCopy.length == 0) throw new IllegalArgumentException("Sensors array cannot be empty");

        Objects.requireNonNull(mac, "mac cannot be null");
        if (mac.isBlank()) throw new IllegalArgumentException("mac cannot be blank");
        if (!mac.matches("([A-F0-9]{2}:){5}[A-F0-9]{2}")) throw new IllegalArgumentException(
                String.format("Invalid MAC format, MAC received: %s. Expected format: XX:XX:XX:XX:XX:XX", mac));

        Set<String> ids = new HashSet<>();
        for (int i = 0; i < sensorsCopy.length; i++) {
            Sensor s = Objects.requireNonNull(sensorsCopy[i],
                    String.format("Null element found in 'sensors' at index %d. All sensors must be initialized before use.", i));

            if (!ids.add(s.getId())) throw new IllegalArgumentException(
                    "Duplicate sensor ID " + s.getId() +
                            " found at index " + i +
                            ". Sensor IDs must be unique within the same board."
            );
        }

        this.mac = mac;
        this.sensors = sensorsCopy;
    }

    public Sensor[] getSensors() {
        return sensors.clone();
    }

    public String getMacAddress() {
        return mac;
    }

    public Reading[] readAll() {
        Reading[] readings = new Reading[sensors.length];
        for (int i = 0; i < sensors.length; i++) {
            readings[i] = sensors[i].read();
        }
        return readings;
    }
}
