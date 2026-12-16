package arrays;

/*
 * Problem: Find the First Repeated Element (Easy)
 *
 * Question:
 *   Given an array of integers, find the first element that appears
 *   more than once. Return -1 if no element is repeated.
 */
import java.util.HashSet;
import java.util.Set;

public class FirstRepeatedElement {

    public static int firstRepeated(int[] arr) {
        Set<Integer> seen = new HashSet<>();

        for (int num : arr) {
            if (seen.contains(num)) {
                return num;
            }
            seen.add(num);
        }

        return -1;
    }

    public static void main(String[] args) {
        System.out.println(firstRepeated(new int[]{1, 2, 3, 2, 1}));
        System.out.println(firstRepeated(new int[]{4, 5, 6}));
    }
}
