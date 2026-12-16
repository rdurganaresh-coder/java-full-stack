package leetcode.arrays.lc_3159_find_occurrences_of_an_element_in_an_array.java;

// Problem: Find Occurrences of an Element in an Array
// Approach 1/2: Finding Indexes of Specific Occurrences
// Source: https://leetcode.com/problems/find-occurrences-of-an-element-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3159 - Find Occurrences of an Element in an Array (Medium)
 *
 * You are given an integer array nums, an integer array queries, and an integer x.
 *
 * For each queries[i], you need to find the index of the queries[i]^th occurrence of x in the nums array.
 * If there are fewer than queries[i] occurrences of x, the answer should be -1 for that query.
 *
 * Return an integer array answer containing the answers to all queries.
 *
 * Example 1:
 *
 * Input: nums = [1,3,1,7], queries = [1,3,2,4], x = 1
 *
 * Output: [0,-1,2,-1]
 *
 * Explanation:
 *
 * - For the 1^st query, the first occurrence of 1 is at index 0.
 *
 * - For the 2^nd query, there are only two occurrences of 1 in nums, so the answer is -1.
 *
 * - For the 3^rd query, the second occurrence of 1 is at index 2.
 *
 * - For the 4^th query, there are only two occurrences of 1 in nums, so the answer is -1.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3], queries = [10], x = 5
 *
 * Output: [-1]
 *
 * Explanation:
 *
 * - For the 1^st query, 5 doesn't exist in nums, so the answer is -1.
 *
 * Constraints:
 *
 * - 1 <= nums.length, queries.length <= 10^5
 *
 * - 1 <= queries[i] <= 10^5
 *
 * - 1 <= nums[i], x <= 10^4
 */
public class Solution3159_FindOccurrencesOfAnElementInAnArray_Approach1 {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        // Map to store occurrence count and corresponding index
        HashMap<Integer, Integer> mp = new HashMap<>();
        int count = 0;  // Counter for occurrences of x
        int n = nums.length;  // Size of the nums array

        // Traverse the nums array to count occurrences of x
        for (int i = 0; i < n; i++) {
            if (nums[i] == x) {
                count++;  // Increment count when x is found
                mp.put(count, i);  // Map the current count to the index i
            }
        }

        // Process each query to find the index of the queries[i]th occurrence of x
        for (int i = 0; i < queries.length; i++) {
            if (mp.containsKey(queries[i])) {
                // If the occurrence exists in the map, update queries[i] with the index
                queries[i] = mp.get(queries[i]);
            } else {
                // If the occurrence does not exist, update queries[i] with -1
                queries[i] = -1;
            }
        }

        // Return the modified queries array containing the results
        return queries;
    }
}
