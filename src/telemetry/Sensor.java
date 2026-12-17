package telemetry;

import java.util.Objects;

public abstract class Sensor {
    private final String id;
    private final String location;
    private final Unit unit;
    private final double minRange;
    private final double maxRange;

    protected Sensor(String id, String location, Unit unit, double minRange, double maxRange) {
        Objects.requireNonNull(id, "id cannot be null");
        if (id.isBlank()) throw new IllegalArgumentException("id cannot be blank");
        Objects.requireNonNull(location, "location cannot be null");
        if (location.isBlank())
            throw new IllegalArgumentException("location cannot be blank");
        Objects.requireNonNull(unit, "unit cannot be null");
        if (!Double.isFinite(minRange) || !Double.isFinite(maxRange))
            throw new IllegalArgumentException("Range limits must be finite numbers");
        if (minRange >= maxRange) throw new IllegalArgumentException("minRange must be less than maxRange");

        this.id = id;
        this.location = location;
        this.unit = unit;
        this.minRange = minRange;
        this.maxRange = maxRange;
    }

    protected abstract double measure();

    public String getId() {
        return id;
    }

    public Unit getUnit() {
        return unit;
    }

    public String getLocation() {
        return location;
    }

    public final Reading read() {
        double value = measure();
        if (!Double.isFinite(value) || value < minRange || value > maxRange)
            throw new IllegalStateException(String.format("Sensor [%s] measured %s, expected a value between %s and %s", id, value, minRange, maxRange));

        return new Reading(id, value, unit, System.currentTimeMillis());
    }

    protected void validateReadingUnit(Reading reading) {
        Objects.requireNonNull(reading, String.format("reading on sensor [%s] cannot be null", this.getId()));

        if (reading.unit() != this.getUnit()) {
            throw new IllegalArgumentException(String.format("[%s] [%s] received a reading from sensor [%s] "
                            + "with value [%s] and unit [%s], expected unit [%s]",
                    this.getClass().getSimpleName(), this.getId(), reading.sensorId(),
                    reading.value(), reading.unit(), this.getUnit()));
        }
    }
}
