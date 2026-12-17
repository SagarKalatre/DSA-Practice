import java.util.HashMap;
import java.util.Map;

public class B_Count_Frequency_of_Each_Element {
    public static void main(String[] args) {
        int[] arr = {2, 3, 2, 4, 3, 2, 5};

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue() + " times");
        }
    }
}
