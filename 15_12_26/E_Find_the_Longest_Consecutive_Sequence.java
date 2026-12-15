// package 15_12_26;

import java.util.HashSet;

public class E_Find_the_Longest_Consecutive_Sequence {
    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};

        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }
        
        int longestLength = 0;

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int count = 1;

                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    count++;
                }
                
                if (count > longestLength) {
                    longestLength = count;
                }
            }
        }

        System.out.println("Longest Consecutive Sequence Length: " + longestLength);
        
    }
}
