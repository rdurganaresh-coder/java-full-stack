package leetcode.trees.lc_0315_count_of_smaller_numbers_after_self.java;

// Problem: Count of Smaller Numbers After Self
// Approach 1/1: 🎯🔥Clean & short solution using binary search✅ || Easyyy Solution
// Source: https://leetcode.com/problems/count-of-smaller-numbers-after-self/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #315 - Count of Smaller Numbers After Self (Hard)
 *
 * Given an integer array nums, return an integer array counts where counts[i] is the number of smaller
 * elements to the right of nums[i].
 *
 * Example 1:
 *
 * Input: nums = [5,2,6,1]
 * Output: [2,1,1,0]
 * Explanation:
 * To the right of 5 there are 2 smaller elements (2 and 1).
 * To the right of 2 there is only 1 smaller element (1).
 * To the right of 6 there is 1 smaller element (1).
 * To the right of 1 there is 0 smaller element.
 *
 * Example 2:
 *
 * Input: nums = [-1]
 * Output: [0]
 *
 * Example 3:
 *
 * Input: nums = [-1,-1]
 * Output: [0,0]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^4 <= nums[i] <= 10^4
 */
public class Solution0315_CountOfSmallerNumbersAfterSelf {
    public List<Integer> countSmaller(int[] nums) {
        List<Integer> li = new ArrayList<>();
        List<Integer> sorted = new ArrayList<>();

        for(int i=nums.length-1;i>=0;i--){
            int ind = insert(sorted,nums[i]);
            li.add(ind);
            sorted.add(ind, nums[i]);
        }

        Collections.reverse(li);
        return li;
    }
    private int insert(List<Integer> arr, int num){
        int l =0;
        int r = arr.size()-1;

        while(l<=r){
            int mid = l+(r-l)/2;
            if(arr.get(mid)< num){
                l = mid+1;
            }else r = mid-1;
        }

        return l;
    }
}
