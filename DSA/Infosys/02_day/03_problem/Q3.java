
import java.util.Scanner;
public class Q3 {
    
    public static int LongestSubStringWithoutReapetingChar(String S1) {
        int[] freq = new int[26];
        int l = 0;
        int longestLength = 0;
        for (int r = 0; r < S1.length(); r++) {
            char ch = S1.charAt(r);
            freq[ch - 'a']++;

            while (freq[ch - 'a'] > 1) {
                char leftChar = S1.charAt(l);
                freq[leftChar - 'a']--;
                l++;
            }
            int currentLenght = r - l + 1;
            longestLength = Math.max(longestLength, currentLenght);
        }
        return longestLength;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First String : ");
        String str1 = sc.next();

        int result = LongestSubStringWithoutReapetingChar(str1);
        System.out.println(result);
        sc.close();
    }
}
