package leetcode.dp.lc_2597_the_number_of_beautiful_subsets.java;

// Problem: The Number of Beautiful Subsets
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/the-number-of-beautiful-subsets/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2597 - The Number of Beautiful Subsets (Medium)
 *
 * You are given an array nums of positive integers and a positive integer k.
 *
 * A subset of nums is beautiful if it does not contain two integers with an absolute difference equal to k.
 *
 * Return the number of non-empty beautiful subsets of the array nums.
 *
 * A subset of nums is an array that can be obtained by deleting some (possibly none) elements from nums.
 * Two subsets are different if and only if the chosen indices to delete are different.
 *
 * Example 1:
 *
 * Input: nums = [2,4,6], k = 2
 * Output: 4
 * Explanation: The beautiful subsets of the array nums are: [2], [4], [6], [2, 6].
 * It can be proved that there are only 4 beautiful subsets in the array [2,4,6].
 *
 * Example 2:
 *
 * Input: nums = [1], k = 1
 * Output: 1
 * Explanation: The beautiful subset of the array nums is [1].
 * It can be proved that there is only 1 beautiful subset in the array [1].
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 18
 *
 * - 1 <= nums[i], k <= 1000
 */
public class Solution2597_TheNumberOfBeautifulSubsets_Approach2 {

    public int beautifulSubsets(int[] nums, int k) {
        // Frequency map to track elements
        Map<Integer, Integer> freqMap = new HashMap<>();
        // Sort nums array
        Arrays.sort(nums);
        return countBeautifulSubsets(nums, k, freqMap, 0) - 1;
    }

    private int countBeautifulSubsets(
        int[] nums,
        int difference,
        Map<Integer, Integer> freqMap,
        int i
    ) {
        // Base case: Return 1 for a subset of size 1
        if (i == nums.length) {
            return 1;
        }
        // Count subsets where nums[i] is not taken
        int totalCount = countBeautifulSubsets(
            nums,
            difference,
            freqMap,
            i + 1
        );

        // If nums[i] can be taken without violating the condition
        if (!freqMap.containsKey(nums[i] - difference)) {
            freqMap.put(nums[i], freqMap.getOrDefault(nums[i], 0) + 1); // Mark nums[i] as taken

            // Recursively count subsets where nums[i] is taken
            totalCount +=
            countBeautifulSubsets(nums, difference, freqMap, i + 1);
            freqMap.put(nums[i], freqMap.get(nums[i]) - 1); // Backtrack: mark nums[i] as not taken

            // Remove nums[i] from freqMap if its count becomes 0
            if (freqMap.get(nums[i]) == 0) {
                freqMap.remove(nums[i]);
            }
        }

        return totalCount;
    }
}
