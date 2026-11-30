package arrays;

/*
 * Problem: Reverse an Array (Easy)
 *
 * Question:
 *   Given an array of integers, reverse the array in place
 *   (without using an extra array).
 */
import java.util.Arrays;

public class ReverseArray {

    public static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        reverse(a);
        System.out.println(Arrays.toString(a));

        int[] b = {10, 20, 30, 40};
        reverse(b);
        System.out.println(Arrays.toString(b));
    }
}
