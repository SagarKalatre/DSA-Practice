// package 06_12_26;

import java.util.HashSet;

public class C_Find_Pair_with_Given_Sum {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15, 3, 6};
        int target = 9;

        HashSet<Integer> set = new HashSet<>();

        for (int a : arr) {
            int remaining = target - a;

            if (set.contains(remaining)) {
                System.out.println("Pair : " + remaining + " + " + a + " = " + target);
            }

            set.add(a);
        }
        // for (int i = 0; i < arr.length; i++) {
        //     for (int j = i + 1; j < arr.length; j++) {
        //         int sum = arr[i] + arr[j];
        //         if (target == sum) {
        //             System.out.println("Pair : " + arr[i] + " " + arr[j]);
        //         }
        //     }
        // }
    }
}
