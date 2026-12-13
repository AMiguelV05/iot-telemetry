package telemetry;

public interface Alertable {
    boolean isAlert(Reading reading);
}
