package arrays;


/*
 * Problem: Move All Zeros to the End (Easy)
 *
 * Question:
 *   Given an array of integers, move all the zeros to the end of the array
 *   while keeping the relative order of the non-zero elements.
 *   Do this in place without using an extra array.
 */
import java.util.Arrays;

public class MoveZerosToEnd {

    public static void moveZeros(int[] arr) {
        int pos = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[pos];
                arr[pos] = arr[i];
                arr[i] = temp;
                pos++;
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {0, 1, 0, 3, 12};
        moveZeros(a);
        System.out.println(Arrays.toString(a));

        int[] b = {4, 0, 5, 0, 0, 6};
        moveZeros(b);
        System.out.println(Arrays.toString(b));
    }
}

