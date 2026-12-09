// package 09_12_26;

import java.util.HashSet;

public class D_Find_All_Pairs_with_Given_Difference {
    public static void main(String[] args) {
        int[] arr = {1, 5, 3, 4, 2};
        int difference = 2;

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        for (int num : arr) {
            int target = num + difference;
            
            if (set.contains(target)) {
                System.out.println(num + " : " + target);
            }
        }

    }
}
