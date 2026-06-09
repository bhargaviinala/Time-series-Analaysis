import java.util.List;

public class JsonExporter {

    public static String export(List<TimeSeriesPoint> data) {
        StringBuilder builder = new StringBuilder();
        builder.append("[");

        for (int i = 0; i < data.size(); i++) {
            TimeSeriesPoint point = data.get(i);
            builder.append("  {");
            builder.append("\"timestamp\": ").append(point.getTimestamp()).append(", ");
            builder.append("\"value\": ").append(point.getValue());
            builder.append("}");

            if (i < data.size() - 1) {
                builder.append(",");
            }
            builder.append("\n");
        }

        builder.append("]");
        return builder.toString();
    }
}
