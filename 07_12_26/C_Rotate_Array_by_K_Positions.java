// package 07_12_26;

import java.util.Arrays;

public class C_Rotate_Array_by_K_Positions {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
        int k = 3;
        int n = arr.length;

        System.out.println("Original Array : " + Arrays.toString(arr));
        k = k % n;
        for (int step = 0; step < k; step++) {
            int last = arr[n - 1];
            
            for (int i = n - 1; i > 0; i--) {
                arr[i] = arr[i - 1];
            }
            arr[0] = last;
        }
        System.out.println("Rotated Array  : " + Arrays.toString(arr));

        // int[] rotated = new int[n];
        // for (int i = 0; i < arr.length; i++) {
        //     int newPos = (i + k) % n;
        //     rotated[newPos] = arr[i];
        // }
        // System.out.println("Reversed from index " + k + " : " + Arrays.toString(rotated));
    }
}
