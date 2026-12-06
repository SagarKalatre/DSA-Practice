// package 06_12_26;

import java.util.Arrays;

public class E_Reverse_an_Array_Without_Extra_Array {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        
        System.out.println("Original Array : " + Arrays.toString(arr));
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
        System.out.println("Reversed Array : " + Arrays.toString(arr));

        // this loop just print arr in revers order not change the original array.
        // for (int i = arr.length - 1; i > 0; i--) {
        //     System.out.println(arr[i]);
        // }
    }
}
