// package 12_12_26;

import java.util.HashMap;
import java.util.Map;

public class E_Find_First_Non_Repeating_Character {
    public static void main(String[] args) {
        String str = "aabbcde";

        HashMap<Character, Integer> map = new HashMap<>();

        int lowestFreq = Integer.MAX_VALUE;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }


        // for (Map.Entry<Character, Integer> entry : map.entrySet()) {
        //     if (entry.getValue() == 1) {
        //         System.out.println("First Non-Repeating Character: " + entry.getKey());
        //         break;
        //     }
        // }

        char result = '\0';

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (map.get(ch) == 1) {
                result = ch;
                break;
            }
        }
        if (result != '\0') {
            System.out.println("First Non-Repeating Character: " + result);
        } else {
            System.out.println("No Non-Repeating Character Found");
        }
    }
}
