package leetcode.stacks_queues.lc_2832_maximal_range_that_each_element_is_maximum_in_it.java;

// Problem: Maximal Range That Each Element Is Maximum in It
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/maximal-range-that-each-element-is-maximum-in-it/

import java.util.*;

public class Solution2832_MaximalRangeThatEachElementIsMaximumInIt {

    public int[] maximumLengthOfRanges(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Stack<Integer> idxStack = new Stack<>();

        // Calculate left boundaries
        for (int currIdx = 0; currIdx < n; currIdx++) {
            while (!idxStack.empty() && nums[idxStack.peek()] < nums[currIdx]) {
                idxStack.pop();
            }
            left[currIdx] = idxStack.empty() ? -1 : idxStack.peek();
            idxStack.push(currIdx);
        }

        // Clear the stack for reuse
        idxStack.clear();

        // Calculate right boundaries
        for (int currIdx = n - 1; currIdx >= 0; currIdx--) {
            while (!idxStack.empty() && nums[idxStack.peek()] < nums[currIdx]) {
                idxStack.pop();
            }
            right[currIdx] = idxStack.empty() ? n : idxStack.peek();
            idxStack.push(currIdx);
        }

        // Calculate the maximal range for each element
        int[] ans = new int[n];
        for (int currIdx = 0; currIdx < n; currIdx++) {
            ans[currIdx] = right[currIdx] - left[currIdx] - 1;
        }

        return ans;
    }
}
