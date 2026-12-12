package telemetry;

import java.util.Random;

public class TemperatureSensor extends Sensor {
    private static final double MIN_TEMPERATURE = -40;
    private static final double MAX_TEMPERATURE = 80;
    private static final double BASE_TEMPERATURE = 24;
    private static final double VARIATION = 8;
    private final Random random = new Random();

    public TemperatureSensor(String id, String location) {
        super(id, location, Unit.CELSIUS, MIN_TEMPERATURE, MAX_TEMPERATURE);
    }

    @Override
    protected double measure() {
        return BASE_TEMPERATURE + random.nextGaussian() * VARIATION;
    }
}
