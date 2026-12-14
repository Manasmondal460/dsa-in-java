package arrays;

/*
 * Problem: Remove All Spaces from a String (Easy)
 *
 * Question:
 *   Given a string, remove all the spaces from it and return the
 *   resulting string.
 */
public class RemoveSpaces {

    public static String removeSpaces(String str) {
        StringBuilder sb = new StringBuilder();

        for (char ch : str.toCharArray()) {
            if (ch != ' ') {
                sb.append(ch);
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(removeSpaces("Hello World"));
        System.out.println(removeSpaces("  a b  c "));
        System.out.println(removeSpaces("Java"));
    }
}