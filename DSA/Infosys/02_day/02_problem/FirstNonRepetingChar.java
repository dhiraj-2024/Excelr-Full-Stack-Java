import java.util.Scanner;
public class FirstNonRepetingChar {
    
    public static int CheckFirstNonRepeatingCharecter(String S1) {
        int[] freq = new int[26];
        for (int i = 0; i < S1.length(); i++) {
            char ch = S1.charAt(i);
            freq[ch - 'a']++;
        }
        for (int i = 0; i < S1.length(); i++) {
            if (freq[S1.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First String : ");
        String str1 = sc.next();

        int result = CheckFirstNonRepeatingCharecter(str1);
        if (result != -1) {
            System.out.println(str1.charAt(result));
        } else {
            System.out.println("No non-repeating character found");
        }
        sc.close();
    }
}
    
