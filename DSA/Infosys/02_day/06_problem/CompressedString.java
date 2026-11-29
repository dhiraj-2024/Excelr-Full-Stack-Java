// P2.3 Sensor Signal Compression [EASY]
// A sensor sends lowercase letters. Each run of the same letter is
// replaced by the letter and the run length. Return the compressed
// string.

import java.util.*;

// "aaabccd" -> "a3b1c2d1"
public class CompressedString {
    public static String CompString(String S) {
        char ch = S.charAt(0);
        int count = 1;
        StringBuilder result = new StringBuilder();

        for (int i = 1; i < S.length(); i++) {
            char currentCh = S.charAt(i);
            if (currentCh == ch) {
                count++;
            } else {

                result.append(ch);
                result.append(count);
                ch = currentCh;
                count = 1;
            }
        }
        result.append(ch);
        result.append(count);
        return result.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your  String : ");
        String str1 = sc.next();
        String result = CompString(str1);
        System.out.println(result);
        sc.close();
    }
}
