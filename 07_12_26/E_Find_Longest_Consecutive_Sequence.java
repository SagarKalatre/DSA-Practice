// package 07_12_26;

import java.util.HashSet;

public class E_Find_Longest_Consecutive_Sequence {
    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};

        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            set.add(num);
        }

        int maxLength = 0;
        int beatStart = 0;

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int currentLength = 1;

                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    currentLength++;
                }

                if (currentLength > maxLength) {
                    maxLength = currentLength;
                    beatStart = num;
                }
            }
        }

        for (int i = 0; i < maxLength; i++) {
            System.out.println((beatStart + i) + " ");
        }
        System.out.println("Max Length : " + maxLength);
    }
}
