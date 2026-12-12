import java.util.HashMap;

public class E_Subarray_Sum_Equals_K_Count_All_Subarrays {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, -2, 2};
        int k = 3;

        HashMap<Integer, Integer> map = new HashMap<>();

        int prefixSum = 0;
        int count = 0;

        map.put(0, 1);

        for (int num : arr) {
            prefixSum += num;

            if (map.containsKey(prefixSum - k)) {
                count += map.get(prefixSum - k);
            }

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        System.out.println("Total Subarrays : " + count);
    }
}
