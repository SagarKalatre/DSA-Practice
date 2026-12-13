// package 13_12_26;

import java.util.HashMap;
import java.util.Map;

public class B_Find_the_Most_Frequent_Character_in_a_String {
    public static void main(String[] args) {
        String str = "programming";

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        char maxChar = ' ';
        int maxCount = 0;

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxChar = entry.getKey();
            }
        }

        System.out.println("Most Frequent Character: " + maxChar);
        System.out.println("Frequency: " + maxCount);
    }
}
