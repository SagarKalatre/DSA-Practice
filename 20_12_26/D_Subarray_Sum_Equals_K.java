// package 20_12_26;

import java.util.HashMap;

public class D_Subarray_Sum_Equals_K {
    public static void main(String[] args) {
        int[] arr = {1, 1, 1};
        int k = 2;

        HashMap<Integer, Integer> map = new HashMap<>();

        int prefix = 0;
        int count = 0;
        map.put(0, 1);

        for (int i = 0; i < arr.length; i++) {
            prefix += arr[i];
            int remaining = prefix - k;

            if (map.containsKey(remaining)) {
                count += map.get(remaining);
            }
            map.put(prefix, map.getOrDefault(prefix, 0) + 1);
        }
        System.out.println("Count : " + count);
    }
}
