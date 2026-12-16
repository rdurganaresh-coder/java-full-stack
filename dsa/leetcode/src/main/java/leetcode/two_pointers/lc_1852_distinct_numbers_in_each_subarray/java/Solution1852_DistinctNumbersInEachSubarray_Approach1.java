package leetcode.two_pointers.lc_1852_distinct_numbers_in_each_subarray.java;

// Problem: Distinct Numbers in Each Subarray
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/distinct-numbers-in-each-subarray/

import java.util.*;

public class Solution1852_DistinctNumbersInEachSubarray_Approach1 {

    public int[] distinctNumbers(int[] nums, int k) {
        int len = nums.length;
        int[] answer = new int[len - k + 1];

        // Map to store number -> frequency count
        Map<Integer, Integer> freqMap = new HashMap<>();

        // Process first window
        for (int pos = 0; pos < k; pos++) {
            freqMap.put(nums[pos], freqMap.getOrDefault(nums[pos], 0) + 1);
        }
        answer[0] = freqMap.size();

        // Slide window and update counts
        for (int pos = k; pos < len; pos++) {
            // Remove leftmost element of previous window
            int leftNum = nums[pos - k];
            freqMap.put(leftNum, freqMap.get(leftNum) - 1);
            freqMap.remove(leftNum, 0);

            // Add rightmost element of current window
            int rightNum = nums[pos];
            freqMap.put(rightNum, freqMap.getOrDefault(rightNum, 0) + 1);

            // Store distinct count for current window
            answer[pos - k + 1] = freqMap.size();
        }

        return answer;
    }
}
