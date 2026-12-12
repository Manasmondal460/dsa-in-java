package arrays;


/*
 * Problem: Check if Two Strings are Anagrams (Easy)
 *
 * Question:
 *   Given two strings, check whether they are anagrams of each other,
 *   meaning both contain the same characters with the same frequencies,
 *   possibly in a different order. Return true if they are anagrams,
 *   otherwise false.
 */
public class AnagramCheck {

    public static boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }

        int[] count = new int[256];

        for (int i = 0; i < a.length(); i++) {
            count[a.charAt(i)]++;
            count[b.charAt(i)]--;
        }

        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("listen", "silent"));
        System.out.println(isAnagram("hello", "world"));
        System.out.println(isAnagram("abc", "ab"));
    }
}
