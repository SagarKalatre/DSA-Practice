// package 08_12_26;

import java.util.Arrays;
import java.util.HashSet;


public class E_Find_First_Repeating_Element {
    public static void main(String[] args) {
        int[] arr = {10, 5, 3, 4, 3, 5, 6};

        HashSet<Integer> unique = new HashSet<>();

        for (int num : arr) {
            if (!unique.add(num)) {
                System.out.println("First Repeating Element: " + num);
                return;
            }
        }
        System.out.println("No repeating element");
    }
}
