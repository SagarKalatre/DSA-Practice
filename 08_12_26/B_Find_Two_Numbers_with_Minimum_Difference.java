// package 08_12_26;

import java.util.Arrays;

public class B_Find_Two_Numbers_with_Minimum_Difference {
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 10, 3};

        Arrays.sort(arr);

        int minDiff = Integer.MAX_VALUE;
        int num1 = 0;
        int num2 = 0;

        for (int i = 1; i < arr.length; i++) {
            int diff = arr[i] - arr[i - 1];

            if (diff < minDiff) {
                minDiff = diff;
                num1 = arr[i - 1];
                num2 = arr[i];
            }
        }

        System.out.println("Minimum Difference Pair: " + num1 + " and " + num2);
        System.out.println("Minimum Difference: " + minDiff);
    }
}
