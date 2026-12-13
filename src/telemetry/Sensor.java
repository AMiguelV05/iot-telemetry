package telemetry;

public abstract class Sensor {
    private final String id;
    private final String location;
    private final Unit unit;
    private final double minRange;
    private final double maxRange;

    protected Sensor(String id, String location, Unit unit, double minRange, double maxRange) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id cannot be null or blank");
        if (location == null || location.isBlank())
            throw new IllegalArgumentException("location cannot be null or blank");
        if (unit == null) throw new IllegalArgumentException("unit cannot be null");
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
}
