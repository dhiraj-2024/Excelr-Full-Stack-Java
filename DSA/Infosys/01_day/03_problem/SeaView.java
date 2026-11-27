import java.util.*;

public class SeaView {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] bh = new int[n];
        for (int i = 0; i < n; i++) {
            bh[i] = sc.nextInt();
        }

        ArrayList<Integer> result = new ArrayList<>();
        int maxRight = bh[n-1];
        result.add(maxRight);

        for (int i = n - 2; i >= 0; i--) {
            if (bh[i] > maxRight) {
                maxRight = bh[i];
                result.add(maxRight);
            }
        }
        Collections.reverse(result);

        for (int x : result) {
            System.out.println(x);
        }
    }

}
