// package 19_12_26;

import java.util.Arrays;
import java.util.Stack;

public class C_Next_Greater_Element {
    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 10, 8};

        Stack<Integer> stack = new Stack<>();

        int[] result = new int[arr.length];
        
        for (int i = arr.length - 1; i >= 0; i--) { 
            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = stack.peek();
            }
            stack.push(arr[i]);
        }
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i] + " ");
        }
    }
}
