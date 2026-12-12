import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Lab02_FunctionalInterfacesAndStreams {

    @FunctionalInterface
    interface BonusRule {
        double apply(double salary);

        default String label() {
            return "StandardBonusRule";
        }
    }

    record Emp(String name, String dept, double salary, List<String> skills) {}

    public static void main(String[] args) {
        BonusRule festiveBonus = sal -> sal * 1.10;
        System.out.println(festiveBonus.label() + " on 50000 -> " + festiveBonus.apply(50000));

        // Function composition: andThen vs compose
        Function<Integer, Integer> dbl = x -> x * 2;
        Function<Integer, Integer> inc = x -> x + 1;
        System.out.println("dbl.andThen(inc)(5) = " + dbl.andThen(inc).apply(5)); // 11
        System.out.println("dbl.compose(inc)(5) = " + dbl.compose(inc).apply(5)); // 12

        List<Emp> emps = List.of(
                new Emp("Asha", "IT", 90000, List.of("Java", "Spring")),
                new Emp("Rohan", "IT", 75000, List.of("Java", "Docker")),
                new Emp("Meera", "HR", 55000, List.of("Recruiting", "Excel")),
                new Emp("Kabir", "Finance", 90000, List.of("SQL", "Excel")),
                new Emp("Neha", "IT", 65000, List.of("React", "TypeScript"))
        );

        Predicate<Emp> inIT = e -> "IT".equals(e.dept());
        Predicate<Emp> highPay = e -> e.salary() >= 70000;
        List<String> itHighEarners = emps.stream()
                .filter(inIT.and(highPay))
                .map(Emp::name)
                .toList();
        System.out.println("\nIT High Earners: " + itHighEarners);

        Map<String, Double> avgByDept = emps.stream()
                .collect(Collectors.groupingBy(Emp::dept, Collectors.averagingDouble(Emp::salary)));
        System.out.println("Avg salary by dept: " + avgByDept);

        Map<Boolean, List<String>> partitioned = emps.stream()
                .collect(Collectors.partitioningBy(
                        e -> e.salary() >= 70000,
                        Collectors.mapping(Emp::name, Collectors.toList())
                ));
        System.out.println("Partitioned (>=70k): " + partitioned);

        Optional<Double> secondHighest = emps.stream()
                .map(Emp::salary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        System.out.println("Second highest distinct salary: " + secondHighest.orElse(0.0));

        String uniqueSkills = emps.stream()
                .flatMap(e -> e.skills().stream())
                .distinct()
                .sorted()
                .collect(Collectors.joining(", "));
        System.out.println("All unique skills: " + uniqueSkills);

        System.out.println("\n=== Lazy Evaluation & Short-Circuit Trace ===");
        Optional<String> firstMatch = Stream.of("a", "bb", "ccc", "dddd")
                .peek(s -> System.out.print("[source:" + s + "] "))
                .filter(s -> s.length() > 1)
                .map(s -> {
                    System.out.print("[map:" + s + "] ");
                    return s.toUpperCase();
                })
                .findFirst();
        System.out.println("\nResult: " + firstMatch.orElse("none"));
    }
}

