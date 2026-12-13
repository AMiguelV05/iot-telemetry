package telemetry;

/**
 * Defines a contract for components capable of determining
 * whether a reading exceeds their alert threshold.
 */
public interface Alertable {

    /**
     * Determines whether the specified reading triggers an alert
     *
     * @param reading the reading to evaluate
     * @return {@code true} if the reading triggers an alert;
     *          {@code false} otherwise
     * @throws NullPointerException if {@code reading} is null
     * @throws IllegalArgumentException if the reading unit
     *         does not match the expected unit
     */
    boolean isAlert(Reading reading);
}
