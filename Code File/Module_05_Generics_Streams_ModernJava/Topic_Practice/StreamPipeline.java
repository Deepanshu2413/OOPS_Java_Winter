// Problem 5.10: Stream API
// Filter numbers > 5 from [2, 8, 5, 10, 8], remove duplicates, square them, and collect to a sorted List.

import java.util.List;
public class StreamPipeline {
    public static void main(String[] args) {
        List<Integer> res = List.of(2, 8, 5, 10, 8).stream()
                .filter(n -> n > 5).distinct().map(n -> n * n).sorted().toList();
        System.out.println(res);
    }
}
