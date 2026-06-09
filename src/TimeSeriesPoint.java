public class TimeSeriesPoint {

    private final long timestamp;
    private final double value;

    public TimeSeriesPoint(long timestamp, double value) {
        this.timestamp = timestamp;
        this.value = value;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public double getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Timestamp: " + timestamp + ", Value: " + value;
    }
}
