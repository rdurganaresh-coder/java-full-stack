package leetcode.two_pointers.lc_1248_count_number_of_nice_subarrays.java;

// Problem: Count Number of Nice Subarrays
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/count-number-of-nice-subarrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1248 - Count Number of Nice Subarrays (Medium)
 *
 * Given an array of integers nums and an integer k. A continuous subarray is called nice if there are k odd
 * numbers on it.
 *
 * Return the number of nice sub-arrays.
 *
 * Example 1:
 *
 * Input: nums = [1,1,2,1,1], k = 3
 * Output: 2
 * Explanation: The only sub-arrays with 3 odd numbers are [1,1,2,1] and [1,2,1,1].
 *
 * Example 2:
 *
 * Input: nums = [2,4,6], k = 1
 * Output: 0
 * Explanation: There are no odd numbers in the array.
 *
 * Example 3:
 *
 * Input: nums = [2,2,2,1,2,2,1,2,2,2], k = 2
 * Output: 16
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 50000
 *
 * - 1 <= nums[i] <= 10^5
 *
 * - 1 <= k <= nums.length
 */
public class Solution1248_CountNumberOfNiceSubarrays_Approach3 {

    public int numberOfSubarrays(int[] nums, int k) {
        int subarrays = 0, initialGap = 0, qsize = 0, start = 0;
        for (int end = 0; end < nums.length; end++) {
            // If current element is odd, increment qsize by 1.
            if (nums[end] % 2 == 1) {
                qsize++;
            }
            // If qsize is k, calculate initialGap and add it in the answer.
            if (qsize == k) {
                initialGap = 0;
                // Calculate the number of even elements in the beginning of
                // subarray.
                while (qsize == k) {
                    qsize -= nums[start] % 2;
                    initialGap++;
                    start++;
                }
            }
            subarrays += initialGap;
        }
        return subarrays;
    }
}
