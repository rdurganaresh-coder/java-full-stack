package leetcode.arrays.lc_0414_third_maximum_number.java;

// Problem: Third Maximum Number
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/third-maximum-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #414 - Third Maximum Number (Easy)
 *
 * You are given an integer array nums.
 *
 * Return the third distinct maximum number in this array. If the third maximum does not exist, return the
 * maximum number.
 *
 * Example 1:
 *
 * Input: nums = [3,2,1]
 * Output: 1
 * Explanation:
 * The first distinct maximum is 3.
 * The second distinct maximum is 2.
 * The third distinct maximum is 1.
 *
 * Example 2:
 *
 * Input: nums = [1,2]
 * Output: 2
 * Explanation:
 * The first distinct maximum is 2.
 * The second distinct maximum is 1.
 * The third distinct maximum does not exist, so the maximum (2) is returned instead.
 *
 * Example 3:
 *
 * Input: nums = [2,2,3,1]
 * Output: 1
 * Explanation:
 * The first distinct maximum is 3.
 * The second distinct maximum is 2 (both 2's are counted together since they have the same value).
 * The third distinct maximum is 1.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^4
 *
 * - -2^31 <= nums[i] <= 2^31 - 1
 *
 * Follow up: Can you find an O(n) solution?
 */
public class Solution0414_ThirdMaximumNumber_Approach3 {
    public int thirdMax(int[] nums) {
        // Sorted set to keep elements in sorted order.
        TreeSet<Integer> sortedNums = new TreeSet<Integer>();
        
        // Iterate on all elements of 'nums' array.
        for (int num : nums) {
            // Do not insert same element again.
            if (sortedNums.contains(num)) {
                continue;
            }
            
            // If sorted set has 3 elements.
            if (sortedNums.size() == 3) {
                // And the smallest element is smaller than current element.
                if (sortedNums.first() < num) {
                    // Then remove the smallest element and push the current element.
                    sortedNums.pollFirst();
                    sortedNums.add(num);
                }
                
            } 
            // Otherwise push the current element of nums array.
            else {
                sortedNums.add(num);
            }
        }
        
        // If sorted set has three elements return the smallest among those 3.
        if (sortedNums.size() == 3) {
            return sortedNums.first();
        }
        
        // Otherwise return the biggest element of nums array.
        return sortedNums.last();
    }
}
