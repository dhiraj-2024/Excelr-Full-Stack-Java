import java.util.Scanner;

public class ValidAnagram {

    public static Boolean CheckAnagram(String S1, String S2) {
        if (S1.length() != S2.length()) {
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < S1.length(); i++) {
            count[S1.charAt(i) - 'a']++;
            count[S2.charAt(i) - 'a']--;
        }
        for (int i = 0; i < count.length; i++) {
            if (count[i] != 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First String : ");
        String str1 = sc.next();
        System.out.println("Enter Your Second String : ");
        String str2 = sc.next();
        
        Boolean result = CheckAnagram(str1, str2);
        System.out.println(result);
        sc.close();
    }
}
