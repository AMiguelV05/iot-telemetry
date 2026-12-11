package telemetry;

public record Reading(String sensorId, double value, Unit unit, long timestampMillis) {
    public Reading {
        if (sensorId == null || sensorId.isBlank()) throw new IllegalArgumentException("sensorId cannot be null or blank");
        if (!Double.isFinite(value)) throw new IllegalArgumentException("value cannot be NaN or Infinity");
        if (unit == null) throw new IllegalArgumentException("unit cannot be null");
        if (timestampMillis < 0) throw new IllegalArgumentException("timestampMillis cannot be negative");
    }
}
