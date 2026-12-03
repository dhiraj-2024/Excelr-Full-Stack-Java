// the same data in 4 collections 

import java.util.*;

public class Q2 {
    public static void main(String[] args) {
        int[] data = { 1, 3, 5, 3, 1 };
        List<Integer> list = new ArrayList<>();
        Set<Integer> hash = new HashSet<>();
        Set<Integer> tree = new TreeSet<>();
        Map<Integer, Integer> map = new HashMap<>();

        for (int x : data) {
            list.add(x);
            hash.add(x);
            tree.add(x);
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        
        System.out.println(list);
        System.out.println(hash.size() + " " + hash.contains(3));
        System.out.println(tree);
        System.out.println(map);
    }
}
