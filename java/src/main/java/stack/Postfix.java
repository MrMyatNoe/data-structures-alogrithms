package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class Postfix {

    static int prec(char op) {
        return (op == '*' || op == '/') ? 2 : 1;
    }

    public static String toPostfix(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder out = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                out.append(c);
            } else {
                while (!stack.isEmpty() && prec(stack.peek()) >= prec(c)) {
                    out.append(stack.pop());
                }
                stack.push(c);
            }
        }
        while (!stack.isEmpty()) {
            out.append(stack.pop());
        }
        return out.toString();
    }

    public static void main(String[] args) {
        System.out.println(toPostfix("a*b+c/d"));
    }
}
