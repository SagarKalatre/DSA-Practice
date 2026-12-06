// package 06_12_26;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class B_Remove_Duplicate_Elements_from_Array {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5, 3};

        LinkedHashSet<Integer> unique = new LinkedHashSet<>();

        for (int i = 0; i < arr.length; i++) {
            unique.add(arr[i]);
        }
        
        System.out.println("Original Array : " + Arrays.toString(arr));
        System.out.println("Array After Removing Duplicates : " + unique);
    }
}
