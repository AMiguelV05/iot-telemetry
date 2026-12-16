package telemetry;

import java.util.Objects;
import java.util.Random;

public class TemperatureSensor extends Sensor implements Alertable {
    private static final double MIN_TEMPERATURE = -40;
    private static final double MAX_TEMPERATURE = 80;
    private static final double BASE_TEMPERATURE = 24;
    private static final double VARIATION = 8;
    private static final double MAX_ALERT_THRESHOLD = 35;
    private final Random random = new Random();

    public TemperatureSensor(String id, String location) {
        super(id, location, Unit.CELSIUS, MIN_TEMPERATURE, MAX_TEMPERATURE);
    }

    @Override
    protected double measure() {
        return BASE_TEMPERATURE + random.nextGaussian() * VARIATION;
    }

    @Override
    public boolean isAlert(Reading reading) {
        Objects.requireNonNull(reading, String.format("reading on sensor [%s] cannot be null", this.getId()));
        if (reading.unit() != this.getUnit())
            throw new IllegalArgumentException(String.format("Temperature sensor [%s] received a reading from sensor [%s] " +
                    "with value [%s] and unit [%s], expected unit [%s]", this.getId(), reading.sensorId(), reading.value(), reading.unit(), this.getUnit()));
        return reading.value() > MAX_ALERT_THRESHOLD;
    }
}
