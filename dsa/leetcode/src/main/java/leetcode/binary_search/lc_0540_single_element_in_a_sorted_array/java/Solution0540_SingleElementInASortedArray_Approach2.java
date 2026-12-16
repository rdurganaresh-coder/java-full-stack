package leetcode.binary_search.lc_0540_single_element_in_a_sorted_array.java;

// Problem: Single Element in a Sorted Array
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/single-element-in-a-sorted-array/

import java.util.*;

/*
----------------------------------
  Time Complexity: O(log(n))
  Space Complexity: O(1)
---------------------------------*/  

/**
 * [PROBLEM STATEMENT]
 * #540 - Single Element in a Sorted Array (Medium)
 *
 * You are given a sorted array consisting of only integers where every element appears exactly twice,
 * except for one element which appears exactly once.
 *
 * Return the single element that appears only once.
 *
 * Your solution must run in O(log n) time and O(1) space.
 *
 * Example 1:
 *
 * Input: nums = [1,1,2,3,3,4,4,8,8]
 * Output: 2
 *
 * Example 2:
 *
 * Input: nums = [3,3,7,7,10,11,11]
 * Output: 10
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 10^5
 */
public class Solution0540_SingleElementInASortedArray_Approach2 {
    public int singleNonDuplicate(int[] nums) {
        int l = 0;
        int r = nums.length-1;

        while(l <= r){
            int m = l + (r-l)/2 ;  
            if((m - 1 < 0 || nums[m-1] != nums[m]) && (m + 1 == nums.length || nums[m] != nums[m+1]))
                return nums[m];

            int leftSize = 0;
            leftSize = (nums[m-1] == nums[m])? m-1 : m;
            if(leftSize % 2 == 1)
                r = m - 1;
            else
                l = m + 1;    
        }
        return -1;
    }
}
