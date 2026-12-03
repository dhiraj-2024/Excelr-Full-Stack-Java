import java.util.*;

public class Q1 {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();
        nums.add(10);
        nums.add(20);
        int total = 0;
        for (int n : nums) {
            total += n;
        }
        System.out.println(total);
        List<String> names = new ArrayList<>(List.of("Dhiraj", "Saee", "Pooja"));
        names.add("Pramod");
        for (String name : names) {
            System.out.println(name);
        }

    }
}
