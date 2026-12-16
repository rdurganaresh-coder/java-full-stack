package leetcode.arrays.lc_1940_longest_common_subsequence_between_sorted_arrays.java;

// Problem: Longest Common Subsequence Between Sorted Arrays
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/longest-common-subsequence-between-sorted-arrays/

import java.util.*;

public class Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach1 {

    public List<Integer> longestCommonSubsequence(int[][] arrays) {
        Map<Integer, Integer> frequencies = new HashMap<>();
        List<Integer> longestCommonSubseq = new ArrayList<>();

        // Count the frequency of each number across all arrays
        for (int[] array : arrays) {
            for (int num : array) {
                frequencies.put(num, frequencies.getOrDefault(num, 0) + 1);
                // If the number appears in all arrays, add it to the result
                if (frequencies.get(num) == arrays.length) {
                    longestCommonSubseq.add(num);
                }
            }
        }

        return longestCommonSubseq;
    }
}
