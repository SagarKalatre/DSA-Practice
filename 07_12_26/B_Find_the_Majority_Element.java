// package 07_12_26;

import java.util.HashMap;

public class B_Find_the_Majority_Element {
    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 2, 2, 2};
        int n = arr.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int key : map.keySet()) {
            if (map.get(key) > n / 2) {
                System.out.println("Majority Element : " + key);
                System.out.println("Count : " + map.get(key));
                return;
            }
        }
        System.out.println("No majority element exists.");
    }
}
