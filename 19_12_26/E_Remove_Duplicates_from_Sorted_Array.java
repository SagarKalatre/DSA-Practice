// package 19_12_26;


import java.util.Arrays;
import java.util.HashSet;

public class E_Remove_Duplicates_from_Sorted_Array {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 3, 4, 4, 5};

        int i = 0;

        for (int j = 1; j < arr.length; j++) {
            if (arr[i] != arr[j]) {
                i++;
                arr[i] = arr[j];
            }
        }
        
        System.out.print("Unique elements: ");
        for (int j = 0; j <= i; j++) {
            System.out.print(arr[j] + " ");
        }
        System.out.println("\nCount : " + arr[i]);
    }
}
