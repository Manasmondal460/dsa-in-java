package arrays;

/*
 * Problem: Remove Duplicates from Sorted Array (Easy)
 *
 * Question:
 *   Given a sorted array of integers, remove the duplicates in place so that
 *   each unique element appears only once. Return the number of unique
 *   elements. The first k positions of the array should hold the unique
 *   elements in their original order.
 */
import java.util.Arrays;

public class RemoveDuplicatesSortedArray {

    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        int k = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[k - 1]) {
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }

    public static void main(String[] args) {
        int[] a = {1, 1, 2, 2, 3, 4, 4};
        int k = removeDuplicates(a);
        System.out.println(k + " " + Arrays.toString(Arrays.copyOf(a, k)));

        int[] b = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int m = removeDuplicates(b);
        System.out.println(m + " " + Arrays.toString(Arrays.copyOf(b, m)));
    }
}

