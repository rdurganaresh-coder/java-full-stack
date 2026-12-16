package leetcode.dp.lc_2597_the_number_of_beautiful_subsets.java;

// Problem: The Number of Beautiful Subsets
// Approach 3/3: Official Editorial #3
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
public class Solution2597_TheNumberOfBeautifulSubsets_Approach3 {

    public int beautifulSubsets(int[] nums, int k) {
        int totalCount = 1;
        Map<Integer, Map<Integer, Integer>> freqMap = new TreeMap<>();

        // Calculate frequencies based on remainder
        for (int num : nums) {
            Map<Integer, Integer> fr = freqMap.getOrDefault(
                num % k,
                new TreeMap<>()
            );
            fr.put(num, fr.getOrDefault(num, 0) + 1);
            freqMap.put(num % k, fr);
        }

        // Calculate subsets for each remainder group
        for (Map.Entry<
            Integer,
            Map<Integer, Integer>
        > entry : freqMap.entrySet()) {
            ArrayList<Pair<Integer, Integer>> subsets = new ArrayList<
                Pair<Integer, Integer>
            >(entry.getValue().entrySet().size());
            for (Map.Entry<Integer, Integer> subsetEntry : entry
                .getValue()
                .entrySet()) {
                subsets.add(
                    new Pair<>(subsetEntry.getKey(), subsetEntry.getValue())
                );
            }
            totalCount *= countBeautifulSubsets(subsets, subsets.size(), k, 0);
        }

        return totalCount - 1;
    }

    private int countBeautifulSubsets(
        ArrayList<Pair<Integer, Integer>> subsets,
        int numSubsets,
        int difference,
        int i
    ) {
        // Base case: Return 1 for a subset of size 1
        if (i == numSubsets) {
            return 1;
        }

        // Calculate subsets where the current subset is not taken
        int skip = countBeautifulSubsets(
            subsets,
            numSubsets,
            difference,
            i + 1
        );
        // Calculate subsets where the current subset is taken
        int take = (1 << subsets.get(i).getValue()) - 1;

        // If next number has a 'difference', calculate subsets; otherwise, move
        // to next
        if (
            i + 1 < numSubsets &&
            subsets.get(i + 1).getKey() - subsets.get(i).getKey() == difference
        ) {
            take *=
            countBeautifulSubsets(subsets, numSubsets, difference, i + 2);
        } else {
            take *=
            countBeautifulSubsets(subsets, numSubsets, difference, i + 1);
        }

        return skip + take; // Return total count of subsets
    }
}
