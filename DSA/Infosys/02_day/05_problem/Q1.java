// P2.2 Number-Plate Mirror [EASY]
// A parking system checks whether a plate reads the same forwards
// and backwards. It ignores everything that is not a letter or digit, and
// ignores upper/lower case. Return 1 if it does, else 0.
import  java.util.*;

public class Q1 {
    public static int MirrorNumberCheck(String str) {
        int l = 0;
        int r = str.length() - 1;
        while (l < r) {
            char a = str.charAt(l);
            char b = str.charAt(r);
            if (!Character.isLetterOrDigit(a)) {
                l++;
                continue;
            }
            if (!Character.isLetterOrDigit(b)) {
                r++;
                continue;
            }
            if (Character.toLowerCase(a) != Character.toLowerCase(b))
                return 0;
            l++;
            r++;
        }
        return 1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First String : ");
        String str1 = sc.next();

        int result = MirrorNumberCheck(str1);
        System.out.println(result);
        sc.close();
    }
}
