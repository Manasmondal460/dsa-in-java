package arrays;


/*
 * Problem: Reverse a String (Easy)
 *
 * Question:
 *   Given a string, reverse it and return the reversed string.
 */
public class ReverseString {

    public static String reverse(String str) {
        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }

        return new String(chars);
    }

    public static void main(String[] args) {
        System.out.println(reverse("hello"));
        System.out.println(reverse("Java"));
        System.out.println(reverse("a"));
    }
}

