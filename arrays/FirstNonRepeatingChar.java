package arrays;


/*
 * Problem: Find the First Non-Repeating Character (Easy)
 *
 * Question:
 *   Given a string, find the first character that does not repeat
 *   anywhere in the string and return it. If every character repeats,
 *   return '-'.
 */
public class FirstNonRepeatingChar {

    public static char firstNonRepeating(String str) {
        int[] count = new int[256];

        for (char ch : str.toCharArray()) {
            count[ch]++;
        }

        for (char ch : str.toCharArray()) {
            if (count[ch] == 1) {
                return ch;
            }
        }

        return '-';
    }

    public static void main(String[] args) {
        System.out.println(firstNonRepeating("leetcode"));
        System.out.println(firstNonRepeating("aabb"));
        System.out.println(firstNonRepeating("swiss"));
    }
}
