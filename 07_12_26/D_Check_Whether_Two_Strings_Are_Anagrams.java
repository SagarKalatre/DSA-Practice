// package 07_12_26;

import java.util.Arrays;
import java.util.HashMap;

public class D_Check_Whether_Two_Strings_Are_Anagrams {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";

        if (str1.length() != str2.length()) {
            System.out.println("Not Anagrams");
            return;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : str1.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (char ch : str2.toCharArray()) {
            if (!map.containsKey(ch)) {
                System.out.println("Not Anagrams");
                return;
            }

            int count = map.get(ch) - 1;
            if (count == 0) {
                map.remove(ch);
            } else {
                map.put(ch, count);
            }
        }

        if (map.isEmpty()) {
            System.out.println("Anagrams");
        } else {
            System.out.println("Not Anagrams");
        }

        // char[] arr1 = str1.toCharArray(); 
        // char[] arr2 = str2.toCharArray(); 

        // Arrays.sort(arr1);
        // Arrays.sort(arr2);

        // if (Arrays.equals(arr1, arr2)) {
        //     System.out.println("Anagrams");
        // } else {
        //     System.out.println("Not Anagrams");
        // }
    }
}
