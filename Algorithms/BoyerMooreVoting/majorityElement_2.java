// Path: Algorithms/MajorityElementII/MajorityElementII.java
// Problem: Find all elements appearing more than n/3 times (LeetCode 229)
// Time: O(n) | Space: O(1)

import java.util.ArrayList;
import java.util.List;

class majorityElement_2 {
    public List<Integer> majorityElement(int[] nums) {
        int candidate1 = 0, candidate2 = 1;  // distinct initial values
        int count1 = 0, count2 = 0;

        // Pass 1: Find up to two potential candidates
        for (int num : nums) {
            if (num == candidate1) {
                count1++;
            } else if (num == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        // Pass 2: Verify the candidates
        count1 = 0;
        count2 = 0;
        for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
        }

        List<Integer> result = new ArrayList<>();
        int n = nums.length;
        if (count1 > n / 3) result.add(candidate1);
        if (count2 > n / 3) result.add(candidate2);
        return result;
    }
}
