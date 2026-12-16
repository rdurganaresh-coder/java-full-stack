package leetcode.dp.lc_0410_split_array_largest_sum.java;

// Problem: Split Array Largest Sum
// Approach 2/3: 💯Understanding The Optimal Way🚀& Problem pattern🔥✔| JAVA 🍵| PYTHON🐍 | C++ ©️| JAVASCRIPT✔
// Source: https://leetcode.com/problems/split-array-largest-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #410 - Split Array Largest Sum (Hard)
 *
 * Given an integer array nums and an integer k, split nums into k non-empty subarrays such that the largest
 * sum of any subarray is minimized.
 *
 * Return the minimized largest sum of the split.
 *
 * A subarray is a contiguous part of the array.
 *
 * Example 1:
 *
 * Input: nums = [7,2,5,10,8], k = 2
 * Output: 18
 * Explanation: There are four ways to split nums into two subarrays.
 * The best way is to split it into [7,2,5] and [10,8], where the largest sum among the two subarrays is only 18.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4,5], k = 2
 * Output: 9
 * Explanation: There are four ways to split nums into two subarrays.
 * The best way is to split it into [1,2,3] and [4,5], where the largest sum among the two subarrays is only 9.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 0 <= nums[i] <= 10^6
 *
 * - 1 <= k <= min(50, nums.length)
 */
public class Solution0410_SplitArrayLargestSum_Approach2 {
    public int splitArray(int[] nums, int k) {
        int low = 0, high = 0;
        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }
        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (isFeasible(nums, mid, k)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
    
    private boolean isFeasible(int[] nums, int maxSum, int k) {
        int count = 1;
        int currentSum = 0;
        for (int num : nums) {
            currentSum += num;
            if (currentSum > maxSum) {
                count++;
                currentSum = num;
                if (count > k) return false;
            }
        }
        return true;
    }
}
