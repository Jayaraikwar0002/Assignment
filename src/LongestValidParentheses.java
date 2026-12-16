import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class LongestValidParentheses {

    public static int longestValidParentheses(String s) {
        if (s == null || s.length() < 2) {
            return 0;
        }

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    // No matching '(' for this ')'
                    stack.push(i);
                } else {
                    maxLength = Math.max(maxLength, i - stack.peek());
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        // Sample test cases
        System.out.println(longestValidParentheses("(()"));    // Output 2
        System.out.println(longestValidParentheses(")()()"));  // Output 4
        System.out.println(longestValidParentheses(""));       // Output 0

        // Optional
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLine()) {
            String input = scanner.nextLine().trim();
            if (input != null && !input.isEmpty()) {
                System.out.println(longestValidParentheses(input));
            }
        }
        scanner.close();
    }
}


