// package 08_12_26;

import java.util.HashMap;


public class C_Find_Subarray_with_Given_Sum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 7, 5};
        int target = 12;

        int prefixSum = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];
            
            int remaining = prefixSum - target;
            
            if (map.containsKey(remaining)) {
                
                int start = map.get(remaining) + 1;
                System.out.print("Subarray Found: ");

                for (int j = start; j <= i; j++) {
                    System.out.print(arr[j] + " ");
                }

                System.out.println("\nSubarray Sum : " + target);
                return;
            }

            map.put(prefixSum, i);
        }
    }
}
