// package 13_12_26;

import java.util.HashMap;
import java.util.Map;

public class A_Find_the_Duplicate_Characters_in_a_String {
    public static void main(String[] args) {
        String str = "programming";

        HashMap<Character, Integer> map = new HashMap<>();

        // for (int i = 0; i < str.length(); i++) {
        //     char ch = str.charAt(i);
        //     map.put(ch, map.getOrDefault(ch, 0) + 1);
        // }

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
    }
}
