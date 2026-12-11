// package 11_12_26;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class B_Group_Anagrams {
    public static void main(String[] args) {
        String[] arr = {"eat", "tea", "tan", "ate", "nat", "bat"};

        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for (String str : arr) {

            char[] ch = str.toCharArray();
            Arrays.sort(ch);
            String key = new String(ch);
            
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(str);
        }
        System.out.println(map.values());
    }
}
