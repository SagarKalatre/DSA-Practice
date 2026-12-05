// package 05_12_26;

import java.util.HashSet;
import java.util.Set;

public class E_Find_Duplicate_Number {
    public static void main(String[] args) {
        // int[] arr = {1, 3, 4, 2, 3};
        int[] arr = {5, 2, 8, 2, 9, 5};

        Set<Integer> seen = new HashSet<>();
        int dup = Integer.MIN_VALUE;
        for (int a : arr) {
            if (!seen.add(a)) {
                System.out.println("Duplicate Number is: " + a);
            }
        }

        // Set<Integer> seen = new HashSet<>();
        // Set<Integer> duplicate = new HashSet<>();

        // for(int a : arr) {
        //     if (!seen.add(a)) {
        //         duplicate.add(a);
        //     }
        // }
        // System.out.println("Duplicate Number is: " + duplicate);

    }
}
