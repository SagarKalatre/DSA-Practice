// package 10_12_26;

import java.util.HashSet;

public class A_Longest_Substring_Without_Repeating_Characters {
    public static void main(String[] args) {
        String str = "abcabcbb";

        int left = 0;
        int maxLength = 0;
        String longest = "";
        HashSet<Character> set = new HashSet<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            while (set.contains(ch)) {
                set.remove(str.charAt(left));
                left++;
            }
            set.add(ch);

            int currentLength = i - left + 1;
            
            if (currentLength > maxLength) {
                maxLength = currentLength;
                longest = str.substring(left, i + 1);
            }
        }
        System.out.println("Longest Substring: " + longest);
        System.out.println("Length: " + maxLength);
    }
}
