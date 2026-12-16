package leetcode.binary_search.lc_0611_valid_triangle_number.java;

// Problem: Valid Triangle Number
// Approach 2/3: Official Editorial #2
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
public class Solution0611_ValidTriangleNumber_Approach2 {
    int binarySearch(int nums[], int l, int r, int x) {
        while (r >= l && r < nums.length) {
            int mid = (l + r) / 2;
            if (nums[mid] >= x)
                r = mid - 1;
            else
                l = mid + 1;
        }
        return l;
    }
    public int triangleNumber(int[] nums) {
        int count = 0;
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            int k = i + 2;
            for (int j = i + 1; j < nums.length - 1 && nums[i] != 0; j++) {
                k = binarySearch(nums, k, nums.length - 1, nums[i] + nums[j]);
                count += k - j - 1;
            }
        }
        return count;
    }
}
