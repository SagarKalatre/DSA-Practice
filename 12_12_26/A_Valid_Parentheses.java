// package 12_12_26;

import java.util.Stack;

public class A_Valid_Parentheses {
    public static void main(String[] args) {
        String str = "{[()]}";
        // String str = "{[(])}";

        Stack<Character> stack = new Stack<>();

        boolean inValid = true;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    inValid = false;
                    break;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {

                    inValid = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            inValid = false;
        }

        if (inValid) {
            System.out.println("Valid Parentheses");
        } else {
            System.out.println("Invalid Parentheses");
        }
    }
}
