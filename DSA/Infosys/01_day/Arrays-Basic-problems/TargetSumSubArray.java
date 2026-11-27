import java.util.Scanner;

public class TargetSumSubArray {

    public static int countPairsWithTargetSum(int n, int[] num, int target) {

        int count = 0;
        for (int i = 0; i < n-1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (num[i] + num[j] == target) {
                    count++;
            }
           }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Length of array :");
        int n = sc.nextInt();
        System.out.println("Enter Elements of array :");
        int[] num = new int[n];
        for (int i = 0; i < n; i++) {
            num[i] = sc.nextInt();
        }
        System.out.println("Enter Targeted sum for Subarray :");
        int target = sc.nextInt();

        int result = countPairsWithTargetSum(n, num, target);
       System.out.println("Total Pairs : " + result);
    }
}
