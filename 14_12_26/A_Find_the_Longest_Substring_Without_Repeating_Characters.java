// package 14_12_26;

import java.util.HashSet;

public class A_Find_the_Longest_Substring_Without_Repeating_Characters {
    public static void main(String[] args) {
        // String str = "abcabcbb";
        String str = "pwwkew";
        String longest = "";

        for (int i = 0; i < str.length(); i++) {

            HashSet<Character> set = new HashSet<>();
            StringBuilder result = new StringBuilder();

            for (int j = i; j < str.length(); j++) {

                char ch = str.charAt(j);

                if (set.add(ch)) {
                    result.append(ch);
                } else {
                    break;
                }
            }
            if (result.length() > longest.length()) {
                longest = result.toString();
            }
        }
        System.out.println("Longest Substring : " + longest);
        System.out.println("Length : " + longest.length());

        // HashSet<Character> set = new HashSet<>();

        // for (int i = 0; i < str.length(); i++) {
        // char ch = str.charAt(i);
        // set.add(ch);
        // }

        // StringBuilder result = new StringBuilder();

        // for (char ch : set) {
        // result.append(ch);
        // }
        // System.out.println("Longest Substring: " + result);
        // System.out.println("Length: " + set.size());

    }
}
