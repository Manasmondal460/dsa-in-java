package arrays;


/*
 * Problem: Count Frequency of Each Element (Easy)
 *
 * Question:
 *   Given an array of integers, count how many times each distinct element
 *   appears in the array and print the frequency of every element.
 */
import java.util.LinkedHashMap;
import java.util.Map;

public class CountFrequency {

    public static Map<Integer, Integer> countFrequency(int[] arr) {
        Map<Integer, Integer> freq = new LinkedHashMap<>();

        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        return freq;
    }

    public static void main(String[] args) {
        System.out.println(countFrequency(new int[]{1, 2, 2, 3, 1, 4, 2}));
        System.out.println(countFrequency(new int[]{5, 5, 5}));
    }
}

