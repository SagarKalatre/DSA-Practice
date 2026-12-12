// package 12_12_26;

import java.util.Stack;

public class C_Check_Palindrome_Using_Stack {
    public static void main(String[] args) {
        // String str = "MADAM";
        String str = "JAVA";

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }

        boolean isPalindrome = true;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }
        // for (int i = 0; i < str.length(); i++) {
        //     if (str.charAt(i) != stack.pop()) {
        //         isPalindrome = false;
        //         break;
        //     }
        // }

        if (isPalindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
