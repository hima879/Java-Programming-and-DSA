// Path: Algorithms/MaxProductSubarray/MaxProductSubarray.java
// Problem: Maximum product of a contiguous subarray
// Time: O(n) | Space: O(1)

public class MaxProductSubarray {

    public static int maxProduct(int[] nums) {
        int maxProd = nums[0];
        int minProd = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Negative numbers flip min ↔ max, so compute both before updating
            if (nums[i] < 0) {
                int temp = maxProd;
                maxProd = minProd;
                minProd = temp;
            }

            maxProd = Math.max(nums[i], maxProd * nums[i]);
            minProd = Math.min(nums[i], minProd * nums[i]);

            result = Math.max(result, maxProd);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, -2, 4};
        System.out.println("Max Product: " + maxProduct(arr)); // 6  → [2, 3]
    }
}
