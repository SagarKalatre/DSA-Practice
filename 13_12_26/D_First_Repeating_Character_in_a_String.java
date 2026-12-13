// package 13_12_26;


import java.util.HashMap;

public class D_First_Repeating_Character_in_a_String {
    public static void main(String[] args) {
        String str = "programming";

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        char firstChar = ' ';
        boolean found = false;

        for (char ch : str.toCharArray()) {
            if (map.get(ch) > 1) {
                firstChar = ch;
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("First Repeating Character: " + firstChar);
        } else {
            System.out.println("Not Founded.....!");
        }
    }
}
