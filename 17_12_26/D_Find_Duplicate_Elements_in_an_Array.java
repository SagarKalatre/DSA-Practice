import java.util.HashMap;
import java.util.HashSet;

public class D_Find_Duplicate_Elements_in_an_Array {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 5, 1, 3, 6};

        HashMap<Integer, Integer> map = new HashMap<>();
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for (int i = 0; i < arr.length; i++) {
            if (map.get(arr[i]) > 1) {
                set.add(arr[i]);
                
            }
        }
        System.out.println(set);
    }
}
