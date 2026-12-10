import java.util.HashMap;

public class C_Find_Majority_Element_Using_Boyer_Moore {
    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 2, 2, 2};
        // int n = arr.length;

        int candidate = 0;
        int count = 0;

        for (int num : arr) {
            if (count == 0) {
                candidate = num;
            } 
            if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        count = 0;

        for (int num  : arr) {
            if (num == candidate) {
                count++;
            }
        }

        if (count > arr.length / 2) {
            System.out.println("Majority Element : " + candidate); 
        } else {
            System.out.println("No majority element exists.");
        }

        // HashMap<Integer, Integer> map = new HashMap<>();

        // for (int num : arr) {
        //     map.put(num, map.getOrDefault(num, 0) + 1);
        // }

        // for (int key : map.keySet()) {
        //     if (map.get(key) > n / 2) {
        //         System.out.println("Majority Element : " + key);
        //         return;
        //     }
        // }
        // System.out.println("No majority element exists.");
    }   
}
