package telemetry;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Represents an ESP32 board identified by a MAC address and equipped with multiple sensors.
 */

public class Esp32 {
    private final String mac;
    private final Sensor[] sensors;


    /**
     * Creates an ESP32 board with the specified MAC address and sensors.
     * The MAC address must follow the format XX:XX:XX:XX:XX:XX and may contain
     * uppercase or lowercase hexadecimal characters. It is stored in uppercase.
     * A defensive copy of the sensors array is stored to prevent external
     * modifications to the array.
     *
     * @param mac the board's MAC address in hexadecimal format (case-insensitive)
     * @param sensors the sensors connected to the board; their IDs must be unique
     * @throws NullPointerException if the MAC address, sensors array, or any sensor element is null
     * @throws IllegalArgumentException if the sensors array is empty, the MAC address is
     *                                  incorrectly formatted, or two or more sensors have the same ID
     */

    public Esp32(String mac, Sensor[] sensors) {
        Sensor[] sensorsCopy = Objects.requireNonNull(sensors, "Sensors array cannot be null").clone();
        if (sensorsCopy.length == 0) throw new IllegalArgumentException("Sensors array cannot be empty");

        Objects.requireNonNull(mac, "mac cannot be null");
        if (!mac.matches("([A-Fa-f0-9]{2}:){5}[A-Fa-f0-9]{2}")) throw new IllegalArgumentException(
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

        this.mac = mac.toUpperCase();
        this.sensors = sensorsCopy;
    }

    /**
     * Returns a copy of the array containing the board's sensors.
     * The copy is shallow: the array is duplicated, but its elements reference the original Sensor objects.
     *
     * @return a shallow copy of the sensors array
     */

    public Sensor[] getSensors() {
        return sensors.clone();
    }

    /**
     * Returns the board's MAC address in uppercase hexadecimal format.
     *
     * @return the board's MAC address in uppercase
     */

    public String getMacAddress() {
        return mac;
    }

    /**
     * Reads data from all sensors connected to the board.
     * The resulting readings follow the same order as the sensors provided to the constructor.
     * If a sensor fails and throws an IllegalStateException, the exception is propagated
     * and no partial results are returned.
     *
     * @return an array containing the readings from all sensors, in sensor order
     * @throws IllegalStateException if any sensor fails while obtaining its reading
     */

    public Reading[] readAll() {
        Reading[] readings = new Reading[sensors.length];
        for (int i = 0; i < sensors.length; i++) {
            readings[i] = sensors[i].read();
        }
        return readings;
    }
}
