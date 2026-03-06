import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;

public class CalculateAverage {

    static class Stats {
        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;
        double sum = 0.0;
        long count = 0;

        void add(double temp) {
            min = Math.min(min, temp);
            max = Math.max(max, temp);
            sum += temp;
            count++;
        }
    }

    private static double round(double sum, double count) {
        final var value = (Math.round(sum * 10.0) / 10.0) / count;
        return Math.round(value * 10.0) / 10.0;
    }

    public static void main(String[] args) throws IOException {

        String file = "measurements.txt";

        Map<String, Stats> stations = new HashMap<>();

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        while ((line = br.readLine()) != null) {

            int sep = line.indexOf(';');

            String station = line.substring(0, sep);
            double temp = Double.parseDouble(line.substring(sep + 1));

            Stats stats = stations.get(station);

            if (stats == null) {
                stats = new Stats();
                stations.put(station, stats);
            }

            stats.add(temp);
        }

        br.close();

        TreeMap<String, Stats> sorted = new TreeMap<>(stations);

        StringBuilder result = new StringBuilder();
        boolean first = true;

        for (Map.Entry<String, Stats> entry : sorted.entrySet()) {

            if (!first) {
                result.append(", ");
            }
            first = false;

            Stats s = entry.getValue();

            double avg = round(s.sum, s.count);

            result.append(entry.getKey())
                  .append("=")
                  .append(String.format("%.1f", s.min))
                  .append("/")
                  .append(String.format("%.1f", avg))
                  .append("/")
                  .append(String.format("%.1f", s.max));
        }

        System.out.println(result);
    }
}