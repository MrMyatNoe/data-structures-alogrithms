package finalbalance;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LongestWithinBudget {

    public static void main(String[] args) {
        System.out.println(longestWithinBudget(Arrays.asList(100, 200, 100, 100, 400), 400)); // expected 3
//        System.out.println(longestWithinBudget(Arrays.asList(100, 200, 300, 400), 500));      // expected 2
//        System.out.println(longestWithinBudget(Arrays.asList(500, 600), 400));                // expected 0
//        System.out.println(longestWithinBudget(Arrays.asList(100, 100, 100), 1000));          // expected 3
//        System.out.println(longestWithinBudget(Arrays.asList(300), 300));                     // expected 1
//        System.out.println(longestWithinBudget(new ArrayList<>(), 100));                      // expected 0
    }

    // Time: O(n)  Space: O(1)
    public static int longestWithinBudget(List<Integer> amounts, long budget) {
        // Write your code here
        int left = 0;
        int best = 0;
        long sum = 0;

        for(int i = 0; i < amounts.size(); i++) {
            sum += amounts.get(i);
            while(sum > budget) {
                sum -= amounts.get(left);
                left++;
            }
            int currentLength = i - left + 1;
            best = Math.max(best, currentLength);
        }
        return best;
    }
}
