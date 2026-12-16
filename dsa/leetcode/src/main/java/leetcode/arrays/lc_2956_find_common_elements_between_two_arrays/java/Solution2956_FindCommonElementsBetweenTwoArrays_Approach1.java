package leetcode.arrays.lc_2956_find_common_elements_between_two_arrays.java;

// Problem: Find Common Elements Between Two Arrays
// Approach 1/2: 💙💙 3 - Optimal  Solution || Hash Set ||💯 FULL Logic Explained with Visualization 💯 || 💙💙
// Source: https://leetcode.com/problems/find-common-elements-between-two-arrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2956 - Find Common Elements Between Two Arrays (Easy)
 *
 * You are given two integer arrays nums1 and nums2 of sizes n and m, respectively. Calculate the following
 * values:
 *
 * - answer1 : the number of indices i such that nums1[i] exists in nums2.
 *
 * - answer2 : the number of indices i such that nums2[i] exists in nums1.
 *
 * Return [answer1,answer2].
 *
 * Example 1:
 *
 * Input: nums1 = [2,3,2], nums2 = [1,2]
 *
 * Output: [2,1]
 *
 * Explanation:
 *
 * Example 2:
 *
 * Input: nums1 = [4,3,2,3,1], nums2 = [2,2,5,2,3,6]
 *
 * Output: [3,4]
 *
 * Explanation:
 *
 * The elements at indices 1, 2, and 3 in nums1 exist in nums2 as well. So answer1 is 3.
 *
 * The elements at indices 0, 1, 3, and 4 in nums2 exist in nums1. So answer2 is 4.
 *
 * Example 3:
 *
 * Input: nums1 = [3,4,2,3], nums2 = [1,5]
 *
 * Output: [0,0]
 *
 * Explanation:
 *
 * No numbers are common between nums1 and nums2, so answer is [0,0].
 *
 * Constraints:
 *
 * - n == nums1.length
 *
 * - m == nums2.length
 *
 * - 1 <= n, m <= 100
 *
 * - 1 <= nums1[i], nums2[i] <= 100
 */
public class Solution2956_FindCommonElementsBetweenTwoArrays_Approach1 {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {

        // Step 1: Build hash sets for fast presence checking
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) set1.add(num);

        Set<Integer> set2 = new HashSet<>();
        for (int num : nums2) set2.add(num);

        int answer1 = 0, answer2 = 0;

        // Step 2: Count how many elements in nums1 exist in nums2
        for (int num : nums1) {
            if (set2.contains(num)) {
                answer1++;
            }
        }

        // Step 3: Count how many elements in nums2 exist in nums1
        for (int num : nums2) {
            if (set1.contains(num)) {
                answer2++;
            }
        }

        // Step 4: Return the results as an array
        return new int[]{answer1, answer2};
    }
}
