// package 08_12_26;

import java.util.HashMap;
import java.util.Map;

public class A_Find_the_Most_Frequent_Element {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 3, 4, 3, 2, 2, 2};

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int a : arr) {
            map.put(a, map.getOrDefault(a, 0) + 1);
        }

        int maxFrequent = 0;
        int mostFrequent = 0;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxFrequent) {
                maxFrequent = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }
        
        System.out.println("Most Frequent Element : " + mostFrequent);
        System.out.println("Frequency : " + maxFrequent);
    }
}
