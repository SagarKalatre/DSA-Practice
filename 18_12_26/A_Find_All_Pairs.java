import java.util.HashMap;

public class A_Find_All_Pairs {
    public static void main(String[] args) {
        int[] arr = {1, 5, 7, -1, 5, 3};
        int target = 6;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int required = target - arr[i];
            if (map.containsKey(required)) {
                System.out.println(required + " : " + arr[i]);
            }
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
    }
}