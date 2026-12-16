package leetcode.linked_list.lc_3507_minimum_pair_removal_to_sort_array_i.java;

// Problem: Minimum Pair Removal to Sort Array I
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/minimum-pair-removal-to-sort-array-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3507 - Minimum Pair Removal to Sort Array I (Easy)
 *
 * Given an array nums, you can perform the following operation any number of times:
 *
 * - Select the adjacent pair with the minimum sum in nums. If multiple such pairs exist, choose the
 * leftmost one.
 *
 * - Replace the pair with their sum.
 *
 * Return the minimum number of operations needed to make the array non-decreasing.
 *
 * An array is said to be non-decreasing if each element is greater than or equal to its previous element
 * (if it exists).
 *
 * Example 1:
 *
 * Input: nums = [5,2,3,1]
 *
 * Output: 2
 *
 * Explanation:
 *
 * - The pair (3,1) has the minimum sum of 4. After replacement, nums = [5,2,4].
 *
 * - The pair (2,4) has the minimum sum of 6. After replacement, nums = [5,6].
 *
 * The array nums became non-decreasing in two operations.
 *
 * Example 2:
 *
 * Input: nums = [1,2,2]
 *
 * Output: 0
 *
 * Explanation:
 *
 * The array nums is already sorted.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 50
 *
 * - -1000 <= nums[i] <= 1000
 */
public class Solution3507_MinimumPairRemovalToSortArrayI_Approach1 {

    public int minimumPairRemoval(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int num : nums) {
            list.add(num);
        }
        var count = 0;

        while (list.size() > 1) {
            var isAscending = true;
            var minSum = Integer.MAX_VALUE;
            var targetIndex = -1;

            for (var i = 0; i < list.size() - 1; i++) {
                var sum = list.get(i) + list.get(i + 1);

                if (list.get(i) > list.get(i + 1)) {
                    isAscending = false;
                }

                if (sum < minSum) {
                    minSum = sum;
                    targetIndex = i;
                }
            }

            if (isAscending) {
                break;
            }

            count++;
            list.set(targetIndex, minSum);
            list.remove(targetIndex + 1);
        }

        return count;
    }
}
