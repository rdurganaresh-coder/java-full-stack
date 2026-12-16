package leetcode.arrays.lc_1005_maximize_sum_of_array_after_k_negations.java;

// Problem: Maximize Sum Of Array After K Negations
// Approach 1/1: 🍵 Chill Explanation || Simple & Easy || Java | C++ | Python
// Source: https://leetcode.com/problems/maximize-sum-of-array-after-k-negations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1005 - Maximize Sum Of Array After K Negations (Easy)
 *
 * Given an integer array nums and an integer k, modify the array in the following way:
 *
 * - choose an index i and replace nums[i] with -nums[i].
 *
 * You should apply this process exactly k times. You may choose the same index i multiple times.
 *
 * Return the largest possible sum of the array after modifying it in this way.
 *
 * Example 1:
 *
 * Input: nums = [4,2,3], k = 1
 * Output: 5
 * Explanation: Choose index 1 and nums becomes [4,-2,3].
 *
 * Example 2:
 *
 * Input: nums = [3,-1,0,2], k = 3
 * Output: 6
 * Explanation: Choose indices (1, 2, 2) and nums becomes [3,1,0,2].
 *
 * Example 3:
 *
 * Input: nums = [2,-3,-1,5,-4], k = 2
 * Output: 13
 * Explanation: Choose indices (1, 4) and nums becomes [2,3,-1,5,4].
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^4
 *
 * - -100 <= nums[i] <= 100
 *
 * - 1 <= k <= 10^4
 */
public class Solution1005_MaximizeSumOfArrayAfterKNegations {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Integer[] arr = Arrays.stream(nums).boxed().toArray(Integer[]::new);
        Arrays.sort(arr, (a, b) -> Math.abs(b) - Math.abs(a));
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0 && k > 0) {
                arr[i] = -arr[i];
                k--;
            }
            sum += arr[i];
        }
        if (k % 2 == 1) {
            sum -= 2 * Math.abs(arr[arr.length - 1]);
        }
        return sum;
    }
}
