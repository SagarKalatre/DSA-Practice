// package 09_12_26;

import java.util.HashSet;

public class A_Find_Intersection_of_Two_Arrays {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7};

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr1) {
            set.add(num);
        }

        HashSet<Integer> result = new HashSet<>();

        for (int num : arr2) {
            if (set.contains(num)) {
                result.add(num);
            }
        }
        System.out.println(result);
    }
}
