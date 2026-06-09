import java.util.List;

public class Main {

    public static void main(String[] args) {
        try {
            TimeSeriesAnalytics analytics = new TimeSeriesAnalytics();
            analytics.loadCSV("data/sample.csv");

            System.out.println("===== LOADED DATA =====");
            for (TimeSeriesPoint point : analytics.getData()) {
                System.out.println(point);
            }

            System.out.println("\n===== RANGE QUERY (1002 to 1004) =====");
            List<TimeSeriesPoint> filteredPoints = analytics.rangeQuery(1002, 1004);
            for (TimeSeriesPoint point : filteredPoints) {
                System.out.println(point);
            }

            System.out.println("\n===== RUNNING AVERAGE =====");
            List<Double> averages = analytics.runningAverage();
            for (int i = 0; i < averages.size(); i++) {
                System.out.printf("%d -> %.4f%n", i + 1, averages.get(i));
            }

            System.out.println("\n===== MAX TRACKING =====");
            List<Double> maxValues = analytics.maxTracking();
            for (int i = 0; i < maxValues.size(); i++) {
                System.out.printf("%d -> %.4f%n", i + 1, maxValues.get(i));
            }

            System.out.println("\n===== JSON EXPORT =====");
            System.out.println(JsonExporter.export(analytics.getData()));

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
