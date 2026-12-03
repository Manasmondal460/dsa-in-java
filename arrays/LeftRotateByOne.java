package arrays;
/*
 * Problem: Left Rotate an Array by One Place (Easy)
 *
 * Question:
 *   Given an array of integers, rotate the array to the left by one place.
 *   The first element moves to the last position and every other element
 *   shifts one position to the left.
 */
import java.util.Arrays;

public class LeftRotateByOne {

    public static void rotateLeft(int[] arr) {
        if (arr.length <= 1) {
            return;
        }

        int first = arr[0];
        for (int i = 1; i < arr.length; i++) {
            arr[i - 1] = arr[i];
        }
        arr[arr.length - 1] = first;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        rotateLeft(a);
        System.out.println(Arrays.toString(a));

        int[] b = {10, 20};
        rotateLeft(b);
        System.out.println(Arrays.toString(b));
    }
}

