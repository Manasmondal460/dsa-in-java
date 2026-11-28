package arrays;


/*
 * Problem: Find the Largest Element in an Array (Easy)
 *
 * Question:
 *   Given an array of integers, find and return the largest element.
 */
public class LargestElement {

    public static int largest(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }

    public static void main(String[] args) {
        System.out.println(largest(new int[]{3, 2, 1, 5, 2}));
        System.out.println(largest(new int[]{-4, -1, -9}));
    }
}

