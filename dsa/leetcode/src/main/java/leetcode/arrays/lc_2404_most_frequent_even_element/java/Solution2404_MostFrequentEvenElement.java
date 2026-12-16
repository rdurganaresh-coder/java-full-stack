package leetcode.arrays.lc_2404_most_frequent_even_element.java;

// Problem: Most Frequent Even Element
// Approach 1/1: Optimized & Easy Approach✅| JAVA/C++/Python/JS | O(n) Time 🚀 |
// Source: https://leetcode.com/problems/most-frequent-even-element/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2404 - Most Frequent Even Element (Easy)
 *
 * Given an integer array nums, return the most frequent even element.
 *
 * If there is a tie, return the smallest one. If there is no such element, return -1.
 *
 * Example 1:
 *
 * Input: nums = [0,1,2,2,4,4,1]
 * Output: 2
 * Explanation:
 * The even elements are 0, 2, and 4. Of these, 2 and 4 appear the most.
 * We return the smallest one, which is 2.
 *
 * Example 2:
 *
 * Input: nums = [4,4,4,9,2,4]
 * Output: 4
 * Explanation: 4 is the even element appears the most.
 *
 * Example 3:
 *
 * Input: nums = [29,47,21,41,13,37,25,7]
 * Output: -1
 * Explanation: There is no even element.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 2000
 *
 * - 0 <= nums[i] <= 10^5
 */
public class Solution2404_MostFrequentEvenElement {
    public int mostFrequentEven(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        int ans = -1;
        int maxFreq = 0;

        for (int num : nums) {
            if (num % 2 != 0) continue; 

            int count = freq.getOrDefault(num, 0) + 1;
            freq.put(num, count);

            if (count > maxFreq || (count == maxFreq && num < ans)) {
                maxFreq = count;
                ans = num;
            }
        }
        
        return ans;
    }
}
