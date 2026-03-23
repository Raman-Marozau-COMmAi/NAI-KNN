import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class main {

    static class Point {
        double[] coords;
        String label;

        Point(double[] coords, String label) {
            this.coords = coords;
            this.label = label;
        }
    }

    static class Neighbor {
        Point point;
        double distance;

        Neighbor(Point point, double distance) {
            this.point = point;
            this.distance = distance;
        }
    }

    static double euclideanDistance(double[] a, double[] b) {
        double sum = 0.0;
        for (int i = 0; i < a.length; i++) {
            double diff = a[i] - b[i];
            sum += diff * diff;
        }
        return Math.sqrt(sum);
    }

    static String classify(Point[] trainingData, double[] query, int k) {
        Neighbor[] neighbors = new Neighbor[trainingData.length];

        for (int i = 0; i < trainingData.length; i++) {
            double dist = euclideanDistance(trainingData[i].coords, query);
            neighbors[i] = new Neighbor(trainingData[i], dist);
        }

        Arrays.sort(neighbors, Comparator.comparingDouble(n -> n.distance));

        Map<String, Integer> votes = new HashMap<>();
        for (int i = 0; i < k; i++) {
            String label = neighbors[i].point.label;
            votes.put(label, votes.getOrDefault(label, 0) + 1);
        }

        String bestLabel = null;
        int maxVotes = -1;

        for (Map.Entry<String, Integer> entry : votes.entrySet()) {
            if (entry.getValue() > maxVotes) {
                maxVotes = entry.getValue();
                bestLabel = entry.getKey();
            }
        }

        return bestLabel;
    }

    static void classifyWithDetails(Point[] trainingData, double[] query, int k) {
        Neighbor[] neighbors = new Neighbor[trainingData.length];

        for (int i = 0; i < trainingData.length; i++) {
            double dist = euclideanDistance(trainingData[i].coords, query);
            neighbors[i] = new Neighbor(trainingData[i], dist);
        }

        Arrays.sort(neighbors, Comparator.comparingDouble(n -> n.distance));

        System.out.println("Точка: " + Arrays.toString(query));
        System.out.println("Все расстояния:");
        for (Neighbor n : neighbors) {
            System.out.printf("Класс %s, точка %s, расстояние = %.4f%n",
                    n.point.label, Arrays.toString(n.point.coords), n.distance);
        }

        Map<String, Integer> votes = new HashMap<>();
        System.out.println("\n" + k + " ближайших соседей:");
        for (int i = 0; i < k; i++) {
            Neighbor n = neighbors[i];
            System.out.printf("%d) Класс %s, точка %s, расстояние = %.4f%n",
                    i + 1, n.point.label, Arrays.toString(n.point.coords), n.distance);
            votes.put(n.point.label, votes.getOrDefault(n.point.label, 0) + 1);
        }

        System.out.println("\nГолоса:");
        for (Map.Entry<String, Integer> entry : votes.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        int maxVotes = -1;
        String bestLabel = null;
        int countMax = 0;

        for (Map.Entry<String, Integer> entry : votes.entrySet()) {
            if (entry.getValue() > maxVotes) {
                maxVotes = entry.getValue();
                bestLabel = entry.getKey();
                countMax = 1;
            } else if (entry.getValue() == maxVotes) {
                countMax++;
            }
        }

        if (countMax > 1) {
            System.out.println("\nНичья между классами.");
            System.out.println("Можно применить tie-break: выбрать класс ближайшего соседа.");
            System.out.println("Тогда ответ: " + neighbors[0].point.label);
        } else {
            System.out.println("\nИтоговый класс: " + bestLabel);
        }

        System.out.println("--------------------------------------------------");
    }

    public static void main(String[] args) {
        int k = 3;

        Point[] task1 = {
                new Point(new double[]{1, 1, 2}, "A"),
                new Point(new double[]{0, 2, 1}, "A"),
                new Point(new double[]{-1, 0, 1}, "A"),
                new Point(new double[]{2, 3, 3}, "B"),
                new Point(new double[]{2, 2, 2}, "B"),
                new Point(new double[]{1, 2, 3}, "B")
        };

        double[] x = {4, 2, 1};
        double[] y = {1, 0, 1};

        classifyWithDetails(task1, x, k);
        classifyWithDetails(task1, y, k);

        Point[] task2 = {
                new Point(new double[]{0, -1, -2}, "A"),
                new Point(new double[]{0, 0, 1}, "A"),
                new Point(new double[]{1, 1, 1}, "B"),
                new Point(new double[]{2, 0, 1}, "B"),
                new Point(new double[]{-1, 2, 3}, "C"),
                new Point(new double[]{-2, 3, 3}, "C")
        };

        double[] v = {0, 2, 1};
        double[] z = {5, 0, 0};

        classifyWithDetails(task2, v, k);
        classifyWithDetails(task2, z, k);
    }
}