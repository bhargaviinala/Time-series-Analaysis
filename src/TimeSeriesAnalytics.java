import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TimeSeriesAnalytics {

    private final List<TimeSeriesPoint> data = new ArrayList<>();

    public void loadCSV(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] parts = line.split(",", 2);
                if (parts.length < 2) {
                    continue;
                }

                long timestamp = Long.parseLong(parts[0].trim());
                double value = Double.parseDouble(parts[1].trim());
                data.add(new TimeSeriesPoint(timestamp, value));
            }
        }
    }

    public List<TimeSeriesPoint> getData() {
        return Collections.unmodifiableList(data);
    }

    public List<TimeSeriesPoint> rangeQuery(long startInclusive, long endInclusive) {
        List<TimeSeriesPoint> result = new ArrayList<>();
        for (TimeSeriesPoint point : data) {
            if (point.getTimestamp() >= startInclusive && point.getTimestamp() <= endInclusive) {
                result.add(point);
            }
        }
        return result;
    }

    public List<Double> runningAverage() {
        List<Double> averages = new ArrayList<>();
        double sum = 0.0;

        for (int i = 0; i < data.size(); i++) {
            sum += data.get(i).getValue();
            averages.add(sum / (i + 1));
        }

        return averages;
    }

    public List<Double> maxTracking() {
        List<Double> maxValues = new ArrayList<>();
        double currentMax = Double.NEGATIVE_INFINITY;

        for (TimeSeriesPoint point : data) {
            currentMax = Math.max(currentMax, point.getValue());
            maxValues.add(currentMax);
        }

        return maxValues;
    }
}
