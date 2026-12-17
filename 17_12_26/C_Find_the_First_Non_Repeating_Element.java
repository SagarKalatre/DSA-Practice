import java.util.HashMap;

public class C_Find_the_First_Non_Repeating_Element {
    public static void main(String[] args) {
        int[] arr = {4, 5, 1, 2, 1, 4, 5};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for (int i = 0; i < arr.length; i++) {
            if (map.get(arr[i]) == 1) {
                System.out.println(arr[i]);
                break;
            }
        }

    }
}
