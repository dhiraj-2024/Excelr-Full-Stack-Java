// P2.1 Voice Assistant Fix [EASY]
// A voice assistant heard a sentence with its words in reverse order.
// The sentence may have several spaces between words and spaces at
// the ends. Return the words in reverse order, separated by single
// spaces.

import java.util.Scanner;



public class Q1 {
    static String ReturnCleanReverseString(String str) {
        String cleaned = str.trim();
        String[] words = cleaned.split("\\s+");
        StringBuilder result = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);
            if (i > 0) {
                result.append(" ");
            }
        }
        return result.toString();

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String result = ReturnCleanReverseString(str);
        System.out.println(result);

        sc.close();
    }
}
