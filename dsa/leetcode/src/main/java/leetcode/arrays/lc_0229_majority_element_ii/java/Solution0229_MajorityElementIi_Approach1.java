package leetcode.arrays.lc_0229_majority_element_ii.java;

// Problem: Majority Element II
// Approach 1/2: 【Video】How we think about a solution - Boyer-Moore Majority Vote Algorithm
// Source: https://leetcode.com/problems/majority-element-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #229 - Majority Element II (Medium)
 *
 * Given an integer array of size n, find all elements that appear more than n / 3 times.
 *
 * Example 1:
 *
 * Input: nums = [3,2,3]
 * Output: [3]
 *
 * Example 2:
 *
 * Input: nums = [1]
 * Output: [1]
 *
 * Example 3:
 *
 * Input: nums = [1,2]
 * Output: [1,2]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 5 * 10^4
 *
 * - -10^9 <= nums[i] <= 10^9
 *
 * Follow up: Could you solve the problem in linear time and in O(1) space?
 */
public class Solution0229_MajorityElementIi_Approach1 {
    public List<Integer> majorityElement(int[] nums) {
        Integer majority1 = 0;
        Integer majority2 = 0;
        int count1 = 0;
        int count2 = 0;

        for (int num : nums) {
            if (num == majority1) {
                count1++;
            } else if (num == majority2) {
                count2++;
            } else if (count1 == 0) {
                majority1 = num;
                count1++;
            } else if (count2 == 0) {
                majority2 = num;
                count2++;
            } else {
                count1--;
                count2--;
            }
        }

        count1 = 0;
        count2 = 0;

        for (int num : nums) {
            if (num == majority1) {
                count1++;
            } else if (num == majority2) {
                count2++;
            }
        }

        List<Integer> res = new ArrayList<>();
        int n = nums.length;

        if (count1 > n / 3) {
            res.add(majority1);
        }
        if (count2 > n / 3) {
            res.add(majority2);
        }

        return res;        
    }
}
