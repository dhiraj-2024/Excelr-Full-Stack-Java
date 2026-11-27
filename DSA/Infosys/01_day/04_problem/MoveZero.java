import java.io.*;
import java.util.StringTokenizer;

public class MoveZero {
    public static void main(String[] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] slots = new int[n];
        for (int i = 0; i < n; i++) {
            slots[i] = Integer.parseInt(st.nextToken());
        }
        // 0 1 0 3 12 
        int w = 0;
        for (int r = 0; r < n; r++)
        {
            if (slots[r] != 0) {
                slots[w] = slots[r];
                w++;
            }
        }
        while (w < n) {
            slots[w] = 0;
            w++;
        }
        
        for (int x : slots) {
            System.out.print(x );
        }

    }
}
