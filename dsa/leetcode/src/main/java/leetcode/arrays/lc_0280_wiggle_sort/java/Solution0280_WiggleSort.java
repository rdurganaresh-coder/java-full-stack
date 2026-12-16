package leetcode.arrays.lc_0280_wiggle_sort.java;

// Problem: Wiggle Sort
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/wiggle-sort/

import java.util.*;

public class Solution0280_WiggleSort {
    public void wiggleSort(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            if ((i % 2 == 0 && nums[i] > nums[i - 1]) 
            || (i % 2 == 1 && nums[i] < nums[i - 1]))
                swap(nums, i, i - 1);
        }
    }
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
