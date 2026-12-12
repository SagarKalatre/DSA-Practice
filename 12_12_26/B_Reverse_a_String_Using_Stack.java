// package 12_12_26;

import java.util.Stack;

public class B_Reverse_a_String_Using_Stack {
    public static void main(String[] args) {
        String str = "JAVA";
        String newStr = "";

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            
            stack.push(ch);

        } 
        
        while (!stack.isEmpty()) {
            char ch = stack.pop();
            // newStr = newStr + ch;
            newStr += ch;
        }

        System.out.println(str);
        System.out.println(newStr);
        
    }
}
