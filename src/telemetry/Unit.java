package telemetry;

public enum Unit {
    CELSIUS("°C"),
    PERCENT("%"),
    LUX("lx");

    private final String symbol;

    Unit(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }
}
