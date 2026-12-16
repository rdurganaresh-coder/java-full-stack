package leetcode.binary_search.lc_0611_valid_triangle_number.java;

// Problem: Valid Triangle Number
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/valid-triangle-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #611 - Valid Triangle Number (Medium)
 *
 * Given an integer array nums, return the number of triplets chosen from the array that can make triangles
 * if we take them as side lengths of a triangle.
 *
 * Example 1:
 *
 * Input: nums = [2,2,3,4]
 * Output: 3
 * Explanation: Valid combinations are:
 * 2,3,4 (using the first 2)
 * 2,3,4 (using the second 2)
 * 2,2,3
 *
 * Example 2:
 *
 * Input: nums = [4,2,3,4]
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 0 <= nums[i] <= 1000
 */
public class Solution0611_ValidTriangleNumber_Approach1 {
    public int triangleNumber(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length - 2; i++) {
            for (int j = i + 1; j < nums.length - 1; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    if (nums[i] + nums[j] > nums[k] && 
                        nums[i] + nums[k] > nums[j] && 
                        nums[j] + nums[k] > nums[i]) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}
