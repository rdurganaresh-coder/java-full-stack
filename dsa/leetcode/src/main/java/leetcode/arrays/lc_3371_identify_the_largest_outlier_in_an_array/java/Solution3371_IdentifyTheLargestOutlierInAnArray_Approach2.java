package leetcode.arrays.lc_3371_identify_the_largest_outlier_in_an_array.java;

// Problem: Identify the Largest Outlier in an Array
// Approach 2/2: Beats 100%...Freq Array!!
// Source: https://leetcode.com/problems/identify-the-largest-outlier-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3371 - Identify the Largest Outlier in an Array (Medium)
 *
 * You are given an integer array nums. This array contains n elements, where exactly n - 2 elements are
 * special numbers. One of the remaining two elements is the sum of these special numbers, and the other is
 * an outlier.
 *
 * An outlier is defined as a number that is neither one of the original special numbers nor the element
 * representing the sum of those numbers.
 *
 * Note that special numbers, the sum element, and the outlier must have distinct indices, but may share the
 * same value.
 *
 * Return the largest potential outlier in nums.
 *
 * Example 1:
 *
 * Input: nums = [2,3,5,10]
 *
 * Output: 10
 *
 * Explanation:
 *
 * The special numbers could be 2 and 3, thus making their sum 5 and the outlier 10.
 *
 * Example 2:
 *
 * Input: nums = [-2,-1,-3,-6,4]
 *
 * Output: 4
 *
 * Explanation:
 *
 * The special numbers could be -2, -1, and -3, thus making their sum -6 and the outlier 4.
 *
 * Example 3:
 *
 * Input: nums = [1,1,1,1,1,5,5]
 *
 * Output: 5
 *
 * Explanation:
 *
 * The special numbers could be 1, 1, 1, 1, and 1, thus making their sum 5 and the other 5 as the outlier.
 *
 * Constraints:
 *
 * - 3 <= nums.length <= 10^5
 *
 * - -1000 <= nums[i] <= 1000
 *
 * - The input is generated such that at least one potential outlier exists in nums.
 */
public class Solution3371_IdentifyTheLargestOutlierInAnArray_Approach2 {
    public int getLargestOutlier(int[] nums) {
        int n = nums.length;
        int[] freq = new int[2001];
        int sum = 0;
        for (int num : nums) {
            freq[num + 1000]++;
            sum += num;
        }
        int max = -1000;
        for (int num : nums) {
            int rem = sum - num - num;
            if (rem + 1000 >= 0 && rem + 1000 <= 2000 && freq[rem + 1000] > (rem == num ? 1 : 0)) {
                max = Math.max(rem, max);
            }
        }
        return max;
    }
}
