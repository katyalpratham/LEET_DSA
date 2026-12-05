
import java.util.Stack;

class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        char first, second;

        for (int i = 0; i < s.length(); i++) {

            second = s.charAt(i);

            if (stack.isEmpty()) {
                stack.push(second);
            }
            else {
                first = stack.peek();

                if (
                    (Math.abs(first - second) == 1) ||
                    (first == 'a' && second == 'z') ||
                    (first == 'z' && second == 'a')
                ) {
                    stack.pop();
                }
                else {
                    stack.push(second);
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }

        return sb.reverse().toString();
    }
}
