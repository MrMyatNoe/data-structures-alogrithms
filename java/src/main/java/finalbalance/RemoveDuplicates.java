package finalbalance;

import java.util.ArrayDeque;
import java.util.Deque;

public class RemoveDuplicates {

    public static void main(String[] args) {
//        System.out.println(removeDuplicates("abbaca"));   // expected ca
//        System.out.println(removeDuplicates("azxxzy"));   // expected ay
//        System.out.println(removeDuplicates("aabb"));     // expected (empty)
//        System.out.println(removeDuplicates("abc"));      // expected abc
//        System.out.println(removeDuplicates(""));         // expected (empty)
        System.out.println(removeDuplicates("aaa"));      // expected a
    }

    public static String removeDuplicates(String s) {
        // Write your code here
        Deque<Character> stack = new ArrayDeque<>();

        for(char c : s.toCharArray()) {
            if(!stack.isEmpty() && stack.peek() == c) {
                stack.pop();
            } else {
                stack.push(c);
            }

        }
        StringBuilder sb = new StringBuilder();
        for(char ch: stack) {
            sb.append(ch);
        }
        return sb.reverse().toString();
    }
}
