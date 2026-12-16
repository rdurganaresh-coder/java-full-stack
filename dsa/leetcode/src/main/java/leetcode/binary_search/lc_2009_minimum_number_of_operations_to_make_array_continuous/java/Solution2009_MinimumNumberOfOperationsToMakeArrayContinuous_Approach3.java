package leetcode.binary_search.lc_2009_minimum_number_of_operations_to_make_array_continuous.java;

// Problem: Minimum Number of Operations to Make Array Continuous
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-array-continuous/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2009 - Minimum Number of Operations to Make Array Continuous (Hard)
 *
 * You are given an integer array nums. In one operation, you can replace any element in nums with any integer.
 *
 * nums is considered continuous if both of the following conditions are fulfilled:
 *
 * - All elements in nums are unique.
 *
 * - The difference between the maximum element and the minimum element in nums equals nums.length - 1.
 *
 * For example, nums = [4, 2, 5, 3] is continuous, but nums = [1, 2, 3, 5, 6] is not continuous.
 *
 * Return the minimum number of operations to make nums continuous.
 *
 * Example 1:
 *
 * Input: nums = [4,2,5,3]
 * Output: 0
 * Explanation: nums is already continuous.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,5,6]
 * Output: 1
 * Explanation: One possible solution is to change the last element to 4.
 * The resulting array is [1,2,3,5,4], which is continuous.
 *
 * Example 3:
 *
 * Input: nums = [1,10,100,1000]
 * Output: 3
 * Explanation: One possible solution is to:
 * - Change the second element to 2.
 * - Change the third element to 3.
 * - Change the fourth element to 4.
 * The resulting array is [1,2,3,4], which is continuous.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^9
 */
public class Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach3 {
    public int minOperations(int[] nums) {
        int length = nums.length;
        Set<Integer> set = new HashSet<>();

        for(int num : nums)
            set.add(num);

        int[] newNums = new int[set.size()];
        int idx = 0;
        for(int num : set)
            newNums[idx++] = num; 

        Arrays.sort(newNums);
        int res = length;
        int r = 0;

        for(int l = 0; l < newNums.length; l++){
            while(r < newNums.length && newNums[r] < newNums[l] + length)
                r += 1;
            int window = r - l;  
            res = Math.min(res, length - window);  
        }
        return res;
    }
}
