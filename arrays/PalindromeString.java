package arrays;


/*
 * Problem: Check if a String is Palindrome (Easy)
 *
 * Question:
 *   Given a string, check whether it is a palindrome, meaning it reads
 *   the same forward and backward. Return true if it is a palindrome,
 *   otherwise false.
 */
public class PalindromeString {

    public static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("madam"));
        System.out.println(isPalindrome("hello"));
        System.out.println(isPalindrome("a"));
    }
}

