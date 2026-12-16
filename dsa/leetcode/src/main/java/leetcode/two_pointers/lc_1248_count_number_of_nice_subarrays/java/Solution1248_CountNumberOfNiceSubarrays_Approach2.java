package leetcode.two_pointers.lc_1248_count_number_of_nice_subarrays.java;

// Problem: Count Number of Nice Subarrays
// Approach 2/3: Official Editorial #2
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
public class Solution1248_CountNumberOfNiceSubarrays_Approach2 {

    public int numberOfSubarrays(int[] nums, int k) {
        Queue<Integer> oddIndices = new LinkedList<>();
        int subarrays = 0;
        int lastPopped = -1;
        int initialGap = 0;

        for (int i = 0; i < nums.length; i++) {
            // If element is odd, append its index to the list.
            if (nums[i] % 2 == 1) {
                oddIndices.offer(i);
            }
            // If the number of odd numbers exceeds k, remove the first odd index.
            if (oddIndices.size() > k) {
                lastPopped = oddIndices.poll();
            }
            // If there are exactly k odd numbers, add the number of even numbers
            // in the beginning of the subarray to the result.
            if (oddIndices.size() == k) {
                initialGap = oddIndices.element() - lastPopped;
                subarrays += initialGap;
            }
        }

        return subarrays;
    }
}
