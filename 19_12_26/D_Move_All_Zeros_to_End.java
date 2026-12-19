// package 19_12_26;

import java.util.Arrays;
import java.util.HashMap;

public class D_Move_All_Zeros_to_End {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};

        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        for (int i = index; i < arr.length; i++) {
            arr[index] = 0;
            index++;
        }
        
        System.out.println(Arrays.toString(arr));
    }
}
