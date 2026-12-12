import java.util.Arrays;

public class Lab02_JaggedMatrixGradebook {

    static void tryModifyPrimitive(int mark) {
        mark = 100; // modifies local copy only
    }

    static void applyGraceMark(int[] studentRow, int subjectIdx, int bonus) {
        if (subjectIdx >= 0 && subjectIdx < studentRow.length) {
            studentRow[subjectIdx] = Math.min(100, studentRow[subjectIdx] + bonus);
        }
    }

    public static void main(String[] args) {
        String[] students = {"Riya", "Kabir", "Meera", "Arjun"};
        int[][] gradebook = {
                {88, 92, 79},
                {65, 74, 34, 81, 69},
                {95, 91},
                {55, 62, 48, 38}
        };

        System.out.println("=== Jagged Gradebook Summary ===");
        for (int i = 0; i < gradebook.length; i++) {
            int sum = 0;
            int max = Integer.MIN_VALUE;
            for (int score : gradebook[i]) {
                sum += score;
                if (score > max) {
                    max = score;
                }
            }
            double avg = (double) sum / gradebook[i].length;
            System.out.printf("%-6s | Subjects: %d | Total: %3d | Avg: %5.2f | Highest: %d%n",
                    students[i], gradebook[i].length, sum, avg, max);
        }

        // Defensive copy before sorting
        int[] originalRow = gradebook[1];
        int[] sortedCopy = Arrays.copyOf(originalRow, originalRow.length);
        Arrays.sort(sortedCopy);
        System.out.println("\nKabir original marks: " + Arrays.toString(originalRow));
        System.out.println("Kabir sorted copy   : " + Arrays.toString(sortedCopy));

        // Labelled break to locate the first failing mark (< 40)
        int failStudent = -1;
        int failSubject = -1;
        search:
        for (int i = 0; i < gradebook.length; i++) {
            for (int j = 0; j < gradebook[i].length; j++) {
                if (gradebook[i][j] < 40) {
                    failStudent = i;
                    failSubject = j;
                    break search;
                }
            }
        }
        if (failStudent != -1) {
            System.out.printf("%nFirst failing mark (<40): %d at [%d][%d] (%s)%n",
                    gradebook[failStudent][failSubject], failStudent, failSubject, students[failStudent]);
        }

        // Pass-by-value verification
        int sampleMark = 55;
        tryModifyPrimitive(sampleMark);
        System.out.println("\nAfter tryModifyPrimitive(55): sampleMark = " + sampleMark);

        applyGraceMark(gradebook[3], 3, 5); // 38 -> 43
        System.out.println("After applyGraceMark on Arjun[3] (+5): " + Arrays.toString(gradebook[3]));
    }
}

