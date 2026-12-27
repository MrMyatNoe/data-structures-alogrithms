package finalbalance;

import java.util.ArrayDeque;
import java.util.Deque;

public class IsBalanced {

    public static void main(String[] args) {
//        System.out.println(isBalanced("{[()]}"));   // expected YES
//        System.out.println(isBalanced("{[(])}"));   // expected NO
//        System.out.println(isBalanced("(("));       // expected NO
        System.out.println(isBalanced("())"));      // expected NO
//        System.out.println(isBalanced("[]{}()"));   // expected YES
//        System.out.println(isBalanced(""));         // expected YES
    }

    public static String isBalanced(String s) {
        // Write your code here
        if(s.isEmpty()) {
            return "YES";
        }
        Deque<Character> stack = new ArrayDeque<>();

        for(Character c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
                continue;
            }
            if(stack.isEmpty()) {
                 return "NO";
            }

            char word = stack.pop();
            if (c == ')' && word != '(') {
                return "NO";
            }
            if (c == ']' && word != '[') {
                return "NO";
            }
            if (c == '}' && word != '{') {
                return "NO";
            }
        }
        return stack.isEmpty() ? "YES" : "NO";
    }
}
