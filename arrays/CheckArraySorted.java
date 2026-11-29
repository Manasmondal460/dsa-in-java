package arrays;


/*
 * Problem: Check if an Array is Sorted (Easy)
 *
 * Question:
 *   Given an array of integers, check whether it is sorted in
 *   non-decreasing (ascending) order. Return true if sorted, otherwise false.
 */
public class CheckArraySorted {

    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isSorted(new int[]{1, 2, 3, 4, 5}));
        System.out.println(isSorted(new int[]{1, 3, 2, 4}));
        System.out.println(isSorted(new int[]{5}));
    }
}
