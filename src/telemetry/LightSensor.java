package telemetry;

import java.util.Random;

public class LightSensor extends Sensor {
    private static final double MIN_LIGHT = 0;
    private static final double MAX_LIGHT = 10000;
    private static final double BASE_LIGHT = 300;
    private static final double VARIATION = 8;
    private final Random random = new Random();

    public LightSensor(String id, String location) {
        super(id, location, Unit.PERCENT, MIN_LIGHT, MAX_LIGHT);
    }

    @Override
    protected double measure() {
        return Math.clamp(BASE_LIGHT + random.nextGaussian() * VARIATION, MIN_LIGHT, MAX_LIGHT);
    }
}
