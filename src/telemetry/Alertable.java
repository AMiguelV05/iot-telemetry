package telemetry;

/**
 * Defines a contract for components capable of determining
 * whether a reading triggers an alert.
 *
 * <p>Readings may originate from any sensor. Only their value
 * and unit are considered when evaluating an alert.</p>
 */
public interface Alertable {

    /**
     * Returns whether the given reading triggers an alert.
     *
     * <p>A reading triggers an alert only when its value strictly
     * exceeds the alert threshold. A value equal to the threshold
     * does not trigger an alert.</p>
     *
     * @param reading the reading to evaluate
     * @return {@code true} if the reading exceeds the alert threshold;
     *         {@code false} otherwise
     * @throws NullPointerException if {@code reading} is {@code null}
     * @throws IllegalArgumentException if the reading unit does not
     *         match the unit this alertable evaluates
     */
    boolean isAlert(Reading reading);
}
