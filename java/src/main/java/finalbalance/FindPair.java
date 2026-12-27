package finalbalance;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindPair {

    public static void main(String[] args) {
        List<Integer> amounts = Arrays.asList(100, 200, 300, 500, 700);

//        System.out.println(findPair(amounts, 1000));                        // expected [2, 4]
//        System.out.println(findPair(amounts, 500));                         // expected [1, 2]
//        System.out.println(findPair(Arrays.asList(100, 200, 300), 1000));   // expected [-1, -1]
//        System.out.println(findPair(Arrays.asList(250, 250), 500));         // expected [0, 1]
//        System.out.println(findPair(Arrays.asList(100), 200));              // expected [-1, -1]
        System.out.println(findPair(new ArrayList<>(), 100));               // expected [-1, -1]
    }

    public static List<Integer> findPair(List<Integer> amounts, int target) {
        // Write your code here
        int left = 0;
        int right = amounts.size() - 1;
        while(left < right) {
//                int leftAmount = amounts.get(left);
//                int rightAmount = amounts.get(right);
//                int sum = leftAmount + rightAmount;
            long sum = (long) amounts.get(left) + amounts.get(right);

//            if(sum < target) {
//                    left++;
//                }
//                if(sum > target) {
//                    right--;
//                }
//                if(sum == target){
//                    return List.of(left, right);
//                }

            if (sum == target) {
                return Arrays.asList(left, right);
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return Arrays.asList(-1, -1);
    }
}
