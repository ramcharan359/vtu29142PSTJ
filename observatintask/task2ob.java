package observatintask;

import java.util.*;

public class task2ob {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt();

            Map<String, List<Double>> sensorData = new LinkedHashMap<>();

            for (int i = 0; i < n; i++) {
                String id = sc.next();
                double temp = sc.nextDouble();
                if (temp > 50) {
                    sensorData.computeIfAbsent(id, k -> new ArrayList<>()).add(temp);
                }
            }

            List<Map.Entry<String, Double>> avgList = new ArrayList<>();
            for (Map.Entry<String, List<Double>> entry : sensorData.entrySet()) {
                List<Double> temps = entry.getValue();
                double sum = 0;
                for (double t : temps) {
                    sum += t;
                }
                avgList.add(new AbstractMap.SimpleEntry<>(entry.getKey(), sum / temps.size()));
            }

            avgList.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

            for (Map.Entry<String, Double> entry : avgList) {
                System.out.printf("%s %.1f\n", entry.getKey(), entry.getValue());
            }
        }
    }
}
