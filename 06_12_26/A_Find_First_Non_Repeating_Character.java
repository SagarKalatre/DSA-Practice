// package 06_12_26;

import java.util.HashMap;

public class A_Find_First_Non_Repeating_Character {
    public static void main(String[] args) {
        String str = "aabbcdeeff";

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }

        
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (map.get(ch) == 1) {
                System.out.println("First Non-Repeating Character : " + ch);
                break;
            }
        }


    }
}
