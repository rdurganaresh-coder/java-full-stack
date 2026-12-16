package leetcode.arrays.lc_1121_divide_array_into_increasing_sequences.java;

// Problem: Divide Array Into Increasing Sequences
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/divide-array-into-increasing-sequences/

import java.util.*;

public class Solution1121_DivideArrayIntoIncreasingSequences {

    public boolean canDivideIntoSubsequences(int[] nums, int k) {
        int pre = nums[0];
        int cnt = 0;
        for (int n : nums) {
            if (n == pre) {
                cnt++;
            } else {
                pre = n;
                cnt = 1;
            }
            if (cnt * k > nums.length) {
                return false;
            }
        }
        return true;
    }
}
