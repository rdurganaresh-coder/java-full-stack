package leetcode.math_bits.lc_1512_number_of_good_pairs.java;

// Problem: Number of Good Pairs
// Approach 1/2: 【Video】How we think about a solution - Python, JavaScript, Java, C++
// Source: https://leetcode.com/problems/number-of-good-pairs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1512 - Number of Good Pairs (Easy)
 *
 * Given an array of integers nums, return the number of good pairs.
 *
 * A pair (i, j) is called good if nums[i] == nums[j] and i < j.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,1,1,3]
 * Output: 4
 * Explanation: There are 4 good pairs (0,3), (0,4), (3,4), (2,5) 0-indexed.
 *
 * Example 2:
 *
 * Input: nums = [1,1,1,1]
 * Output: 6
 * Explanation: Each pair in the array are good.
 *
 * Example 3:
 *
 * Input: nums = [1,2,3]
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 1 <= nums[i] <= 100
 */
public class Solution1512_NumberOfGoodPairs_Approach1 {
    public int numIdenticalPairs(int[] nums) {
        Map<Integer, Integer> pairs = new HashMap<>();
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (pairs.containsKey(nums[i])) {
                count += pairs.get(nums[i]);
            }
            pairs.put(nums[i], pairs.getOrDefault(nums[i], 0) + 1);
        }

        return count;        
    }
}
