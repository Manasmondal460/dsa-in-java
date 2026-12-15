package arrays;

/*
 * Problem: Count Words in a String (Easy)
 *
 * Question:
 *   Given a string, count the number of words in it. Words are separated
 *   by one or more spaces. Leading and trailing spaces should be ignored.
 */
public class CountWords {

    public static int countWords(String str) {
        String trimmed = str.trim();

        if (trimmed.isEmpty()) {
            return 0;
        }

        return trimmed.split("\\s+").length;
    }

    public static void main(String[] args) {
        System.out.println(countWords("Hello World"));
        System.out.println(countWords("  I love   Java  "));
        System.out.println(countWords(""));
    }
}
