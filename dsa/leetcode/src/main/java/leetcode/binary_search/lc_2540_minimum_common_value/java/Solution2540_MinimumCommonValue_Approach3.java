package leetcode.binary_search.lc_2540_minimum_common_value.java;

// Problem: Minimum Common Value
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/minimum-common-value/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2540 - Minimum Common Value (Easy)
 *
 * Given two integer arrays nums1 and nums2, sorted in non-decreasing order, return the minimum integer
 * common to both arrays. If there is no common integer amongst nums1 and nums2, return -1.
 *
 * Note that an integer is said to be common to nums1 and nums2 if both arrays have at least one occurrence
 * of that integer.
 *
 * Example 1:
 *
 * Input: nums1 = [1,2,3], nums2 = [2,4]
 * Output: 2
 * Explanation: The smallest element common to both arrays is 2, so we return 2.
 *
 * Example 2:
 *
 * Input: nums1 = [1,2,3,6], nums2 = [2,3,4,5]
 * Output: 2
 * Explanation: There are two common elements in the array 2 and 3 out of which 2 is the smallest, so 2 is
 * returned.
 *
 * Constraints:
 *
 * - 1 <= nums1.length, nums2.length <= 10^5
 *
 * - 1 <= nums1[i], nums2[j] <= 10^9
 *
 * - Both nums1 and nums2 are sorted in non-decreasing order.
 */
public class Solution2540_MinimumCommonValue_Approach3 {
    public int getCommon(int[] nums1, int[] nums2) {
        // Binary search should be done on the larger array
        // If nums1 is longer, call getCommon with the arrays swapped
        if (nums1.length > nums2.length) {
            return getCommon(nums2, nums1);
        }
        
        // Search for each element of nums1 in nums2
        // Return the first common element found
        for (int num : nums1) {
            if (binarySearch(num, nums2)) {
                return num;
            }
        }

        // Return -1 if there are no common elements
        return -1;
    }

    private boolean binarySearch(int target, int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > target) {
                right = mid - 1;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                return true;
            }
        }
        return false;
    }
}
