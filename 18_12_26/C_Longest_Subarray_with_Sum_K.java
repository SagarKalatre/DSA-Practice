// package 18_12_26;

import java.util.HashMap;

public class C_Longest_Subarray_with_Sum_K {
    public static void main(String[] args) {
        int[] arr = {10, 5, 2, 7, 1, -10};
        int k = 15;

        HashMap<Integer, Integer> map = new HashMap<>();
        
        map.put(0, -1);

        int prefixSum = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];
            int required = prefixSum - k;
            if (map.containsKey(required)) {
                int length = i - map.get(required);
                maxLength = Math.max(maxLength, length);
            }
            if (!map.containsKey(prefixSum)) {
                map.put(prefixSum, i);
            }
        }
        System.out.println("Longest Subarray Length: " + maxLength);
    }
}
