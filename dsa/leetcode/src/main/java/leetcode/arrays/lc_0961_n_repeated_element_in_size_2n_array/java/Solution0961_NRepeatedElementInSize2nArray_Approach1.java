package leetcode.arrays.lc_0961_n_repeated_element_in_size_2n_array.java;

// Problem: N-Repeated Element in Size 2N Array
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/n-repeated-element-in-size-2n-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #961 - N-Repeated Element in Size 2N Array (Easy)
 *
 * You are given an integer array nums with the following properties:
 *
 * - nums.length == 2 * n.
 *
 * - nums contains n + 1 unique values, n of which occur exactly once in the array.
 *
 * - Exactly one element of nums is repeated n times.
 *
 * Return the element that is repeated n times.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,3]
 * Output: 3
 *
 * Example 2:
 *
 * Input: nums = [2,1,2,5,3,2]
 * Output: 2
 *
 * Example 3:
 *
 * Input: nums = [5,1,5,2,5,3,5,4]
 * Output: 5
 *
 * Constraints:
 *
 * - 2 <= n <= 5000
 *
 * - nums.length == 2 * n
 *
 * - 0 <= nums[i] <= 10^4
 *
 * - nums contains n + 1 unique elements and one of them is repeated exactly n times.
 */
public class Solution0961_NRepeatedElementInSize2nArray_Approach1 {
    public int repeatedNTimes(int[] A) {
        Map<Integer, Integer> count = new HashMap();
        for (int x: A) {
            count.put(x, count.getOrDefault(x, 0) + 1);
        }

        for (int k: count.keySet())
            if (count.get(k) > 1)
                return k;

        throw null;
    }
}
