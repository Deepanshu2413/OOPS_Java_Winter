import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Lab01_GenericsAndWildcardsPECS {

    static class Pair<K, V> {
        private final K key;
        private final V value;

        Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public String toString() {
            return "(" + key + ", " + value + ")";
        }
    }

    static class StatsBox<T extends Number> {
        private final List<T> values;

        StatsBox(List<T> values) {
            this.values = List.copyOf(values);
        }

        double average() {
            if (values.isEmpty()) return 0.0;
            double sum = 0.0;
            for (T v : values) {
                sum += v.doubleValue();
            }
            return sum / values.size();
        }
    }

    static <T extends Comparable<T>> Optional<T> findMax(List<T> items) {
        if (items == null || items.isEmpty()) {
            return Optional.empty();
        }
        T best = items.get(0);
        for (int i = 1; i < items.size(); i++) {
            if (items.get(i).compareTo(best) > 0) {
                best = items.get(i);
            }
        }
        return Optional.of(best);
    }

    // Producer Extends: reads values as Number
    static double sumNumbers(List<? extends Number> producer) {
        double sum = 0.0;
        for (Number n : producer) {
            sum += n.doubleValue();
        }
        return sum;
    }

    // Consumer Super: writes Integer values safely
    static void addDefaultIntegers(List<? super Integer> consumer) {
        consumer.add(10);
        consumer.add(20);
    }

    // PECS combined: src produces T, dest consumes T
    static <T> void copyAll(List<? extends T> src, List<? super T> dest) {
        for (T item : src) {
            dest.add(item);
        }
    }

    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("Module", 5);
        System.out.println("Pair: " + p);

        StatsBox<Double> doubleStats = new StatsBox<>(List.of(10.5, 20.5, 30.0));
        System.out.printf("StatsBox average: %.2f%n", doubleStats.average());

        System.out.println("Max Integer: " + findMax(List.of(4, 19, 7, 12)).orElse(-1));
        System.out.println("Max String : " + findMax(List.of("Java", "Streams", "Generics")).orElse("none"));
        System.out.println("Max Empty  : " + findMax(List.<Integer>of()));

        List<Integer> ints = List.of(1, 2, 3, 4);
        List<Double> doubles = List.of(1.5, 2.5);
        System.out.println("sumNumbers(ints)   : " + sumNumbers(ints));
        System.out.println("sumNumbers(doubles): " + sumNumbers(doubles));

        List<Number> numberTarget = new ArrayList<>();
        addDefaultIntegers(numberTarget);
        copyAll(doubles, numberTarget);
        System.out.println("PECS target List<Number>: " + numberTarget);

        // Type erasure verification
        List<String> ls = new ArrayList<>();
        List<Integer> li = new ArrayList<>();
        System.out.println("Runtime class equal after type erasure: " + (ls.getClass() == li.getClass()));
    }
}

