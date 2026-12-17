package telemetry;

import java.util.Objects;

public record Reading(String sensorId, double value, Unit unit, long timestampMillis) {
    public Reading {
        Objects.requireNonNull(sensorId, "Sensor ID cannot be null");
        if (sensorId.isBlank()) throw new IllegalArgumentException("sensorId cannot be blank");
        if (!Double.isFinite(value)) throw new IllegalArgumentException("value cannot be NaN or Infinity");
        Objects.requireNonNull(unit, "unit cannot be null");
        if (timestampMillis < 0) throw new IllegalArgumentException("timestampMillis cannot be negative");
    }
}
