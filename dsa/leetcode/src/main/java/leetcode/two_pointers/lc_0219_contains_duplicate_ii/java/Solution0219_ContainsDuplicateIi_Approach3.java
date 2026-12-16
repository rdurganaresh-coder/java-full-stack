package leetcode.two_pointers.lc_0219_contains_duplicate_ii.java;

// Problem: Contains Duplicate II
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/contains-duplicate-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #219 - Contains Duplicate II (Easy)
 *
 * Given an integer array nums and an integer k, return true if there are two distinct indices i and j in
 * the array such that nums[i] == nums[j] and abs(i - j) <= k.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,1], k = 3
 * Output: true
 *
 * Example 2:
 *
 * Input: nums = [1,0,1,1], k = 1
 * Output: true
 *
 * Example 3:
 *
 * Input: nums = [1,2,3,1,2,3], k = 2
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^9 <= nums[i] <= 10^9
 *
 * - 0 <= k <= 10^5
 */
public class Solution0219_ContainsDuplicateIi_Approach3 {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        
        Set<Integer> window = new HashSet<>();
        int left = 0;
        for (int right = 0; right < nums.length; right++) {

            if (window.size() > k) {
                window.remove(nums[left]);
                left++;
            }

            if (window.contains(nums[right])) {
                return true;
            }

            window.add(nums[right]);
        }

        return false;
    }
}
