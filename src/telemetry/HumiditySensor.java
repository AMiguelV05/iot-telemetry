package telemetry;

import java.util.Objects;
import java.util.Random;

public class HumiditySensor extends Sensor implements Alertable {
    private static final double MIN_HUMIDITY = 0;
    private static final double MAX_HUMIDITY = 100;
    private static final double BASE_HUMIDITY = 55;
    private static final double VARIATION = 15;
    private static final double MAX_ALERT_THRESHOLD = 80;
    private final Random random = new Random();

    public HumiditySensor(String id, String location) {
        super(id, location, Unit.PERCENT, MIN_HUMIDITY, MAX_HUMIDITY);
    }

    @Override
    protected double measure() {
        return Math.clamp(BASE_HUMIDITY + random.nextGaussian() * VARIATION, MIN_HUMIDITY, MAX_HUMIDITY);
    }

    @Override
    public boolean isAlert(Reading reading) {
        Objects.requireNonNull(reading, String.format("reading on sensor [%s] cannot be null", this.getId()));
        if (reading.unit() != this.getUnit())
            throw new IllegalArgumentException(String.format("Humidity sensor [%s] recieved a reading from sensor [%s] " +
                    "with value [%s] and unit [%s], expected unit [%s]", this.getId(), reading.sensorId(), reading.value(), reading.unit(), this.getUnit()));
        return reading.value() > MAX_ALERT_THRESHOLD;
    }
}
