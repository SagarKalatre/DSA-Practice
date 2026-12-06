// package 06_12_26;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class D_Move_All_Zeros_to_End {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12, 0, 5};

        System.out.println("Original Array : " + Arrays.toString(arr));
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        int position = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[position] = arr[i];
                position++;
            }
        }

        for (int i = position; i < arr.length; i++) {
            arr[i] = 0;
        }

        System.out.println("After Moving Zeros: " + Arrays.toString(arr));
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }
    }
}
