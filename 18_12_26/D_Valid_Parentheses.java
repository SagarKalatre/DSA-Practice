import java.util.Stack;

public class D_Valid_Parentheses {
    public static void main(String[] args) {
        String str = "{[()]}";

        Stack<Character> stack = new Stack<>();

        boolean isValid = true;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    isValid = false;
                    break;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {

                    isValid = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            isValid = false;
        }

        if (isValid) {
            System.out.println("Valid Parentheses");
        } else {
            System.out.println("Not Valid Parentheses");
        }
    }
}
