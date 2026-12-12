// Problem 1.8: Arrays and Multidimensional Arrays
// Create a 2D jagged array representing 2 batches with 3 and 2 scores respectively, sort a copy of batch 1, and print both.

import java.util.Arrays;
public class JaggedArraysDemo {
    public static void main(String[] args) {
        int[][] scores = { {88, 72, 95}, {64, 91} };
        int[] copy = Arrays.copyOf(scores[0], scores[0].length);
        Arrays.sort(copy);
        System.out.println("Original batch 1: " + Arrays.toString(scores[0]));
        System.out.println("Sorted copy     : " + Arrays.toString(copy));
    }
}
