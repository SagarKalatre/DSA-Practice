// package 07_12_26;

import java.util.HashSet;

public class A_Find_Common_Elements_in_Two_Arrays {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7};

        // HashSet<Integer> set = new HashSet<>();
        // HashSet<Integer> commonSet = new HashSet<>();

        // for (int num : arr1) {
        //     set.add(num);
        // }

        // for (int num : arr2) {
        //     if (set.contains(num)) {
        //         commonSet.add(num);
        //     }
        // }
        // System.out.println("Common Elements : " + commonSet);

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr1) {
            set.add(num);
        }

        for (int num : arr2) {
            // if (set.contains(num)) {
            //     System.out.println(num + " ");
            //     set.remove(num);
            // }

            if (set.remove(num)) {
                System.out.println(num + " ");
            }
        }

    } 
}
