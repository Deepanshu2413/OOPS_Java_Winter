import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

public class Lab02_StringsComparisonAndConcurrency {

    static boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            while (i < j && !Character.isLetterOrDigit(s.charAt(i))) i++;
            while (i < j && !Character.isLetterOrDigit(s.charAt(j))) j--;
            if (Character.toLowerCase(s.charAt(i++)) != Character.toLowerCase(s.charAt(j--))) {
                return false;
            }
        }
        return true;
    }

    static String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        Collections.reverse(Arrays.asList(words));
        return String.join(" ", words);
    }

    static boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) return false;
        int[] counts = new int[26];
        for (int i = 0; i < a.length(); i++) {
            counts[Character.toLowerCase(a.charAt(i)) - 'a']++;
            counts[Character.toLowerCase(b.charAt(i)) - 'a']--;
        }
        for (int c : counts) {
            if (c != 0) return false;
        }
        return true;
    }

    static String compress(String s) {
        if (s.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); ) {
            int j = i;
            while (j < s.length() && s.charAt(j) == s.charAt(i)) j++;
            sb.append(s.charAt(i)).append(j - i);
            i = j;
        }
        return sb.toString();
    }

    static class Student implements Comparable<Student> {
        final int roll;
        final String name;
        final double marks;

        Student(int roll, String name, double marks) {
            this.roll = roll;
            this.name = name;
            this.marks = marks;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Student s)) return false;
            return roll == s.roll && Objects.equals(name, s.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(roll, name);
        }

        @Override
        public int compareTo(Student o) {
            return Double.compare(o.marks, this.marks); // marks descending
        }

        @Override
        public String toString() {
            return roll + ":" + name + "(" + marks + ")";
        }
    }

    static class OddEvenPrinter {
        private int n = 1;
        private final int max;

        OddEvenPrinter(int max) { this.max = max; }

        synchronized void print(boolean isOddTurn) throws InterruptedException {
            while (n <= max) {
                if ((n % 2 == 1) != isOddTurn) {
                    wait();
                } else {
                    System.out.print(Thread.currentThread().getName() + ":" + n++ + " ");
                    notifyAll();
                }
            }
            notifyAll();
        }
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        System.out.println("=== 1. String Algorithms ===");
        System.out.println("isPalindrome(\"A man, a plan, a canal: Panama\"): "
                + isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println("reverseWords(\"  Java   OOP  Prep \"): '" + reverseWords("  Java   OOP  Prep ") + "'");
        System.out.println("isAnagram(\"listen\", \"silent\"): " + isAnagram("listen", "silent"));
        System.out.println("compress(\"aaabcc\"): " + compress("aaabcc"));

        System.out.println("\n=== 2. Student Comparable, equals/hashCode ===");
        List<Student> students = new ArrayList<>(List.of(
                new Student(102, "Riya", 88.5),
                new Student(101, "Asha", 94.0),
                new Student(103, "Karan", 88.5)
        ));
        Collections.sort(students);
        System.out.println("Sorted by marks desc: " + students);
        students.sort(Comparator.comparing((Student s) -> s.name).thenComparingInt(s -> s.roll));
        System.out.println("Sorted by name, roll: " + students);

        Set<Student> studentSet = new HashSet<>(students);
        System.out.println("HashSet lookup matches equal Student: "
                + studentSet.contains(new Student(101, "Asha", 94.0)));

        System.out.println("\n=== 3. Alternating Odd-Even Threads ===");
        OddEvenPrinter printer = new OddEvenPrinter(10);
        Thread tOdd = new Thread(() -> {
            try { printer.print(true); } catch (InterruptedException ignored) {}
        }, "odd");
        Thread tEven = new Thread(() -> {
            try { printer.print(false); } catch (InterruptedException ignored) {}
        }, "even");
        tOdd.start();
        tEven.start();
        tOdd.join();
        tEven.join();
        System.out.println();

        System.out.println("\n=== 4. Parallel Sum (1..1000) ===");
        int[] arr = IntStream.rangeClosed(1, 1000).toArray();
        ExecutorService pool = Executors.newFixedThreadPool(4);
        List<Future<Long>> futures = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            final int from = i * 250, to = from + 250;
            futures.add(pool.submit(() -> {
                long sum = 0;
                for (int k = from; k < to; k++) sum += arr[k];
                return sum;
            }));
        }
        long total = 0;
        for (Future<Long> f : futures) total += f.get();
        pool.shutdown();
        System.out.println("Parallel sum = " + total);
    }
}

