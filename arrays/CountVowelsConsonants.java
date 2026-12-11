package arrays;


/*
 * Problem: Count Vowels and Consonants (Easy)
 *
 * Question:
 *   Given a string, count the number of vowels and the number of
 *   consonants in it. Ignore spaces, digits and special characters.
 */
public class CountVowelsConsonants {

    public static int[] count(String str) {
        int vowels = 0;
        int consonants = 0;

        for (char ch : str.toLowerCase().toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        return new int[]{vowels, consonants};
    }

    public static void main(String[] args) {
        int[] r1 = count("Hello World");
        System.out.println("Vowels: " + r1[0] + ", Consonants: " + r1[1]);

        int[] r2 = count("Java 123");
        System.out.println("Vowels: " + r2[0] + ", Consonants: " + r2[1]);
    }
}
