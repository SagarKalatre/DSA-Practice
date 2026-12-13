// package 13_12_26;

import java.util.HashMap;

public class C_Check_Whether_Two_Strings_Are_Anagrams {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";

        if (str1.length() != str2.length()) {
            System.out.println("Not Strings are Anagrams");
            return;
        }
        
        HashMap<Character, Integer> map = new HashMap<>();

        for (char s1 : str1.toCharArray()) {
            map.put(s1, map.getOrDefault(s1, 0) + 1);
        }

        for (char s2 : str2.toCharArray()) {
            map.put(s2, map.getOrDefault(s2, 0) - 1);   
        }

        boolean isAnagrams = true;

        for (int count : map.values()) {
            if (count != 0) {
                isAnagrams = false;
                break;
            }
        }

        if (isAnagrams) {
            System.out.println("Strings are Anagrams");
        } else {
            System.out.println("Not Strings are Anagrams");
        }
    }
}
