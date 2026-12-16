package leetcode.arrays.lc_1207_unique_number_of_occurrences.java;

// Problem: Unique Number of Occurrences
// Approach 1/2: 😼 2 Approaches | 0ms in Java | Frequency Array
// Source: https://leetcode.com/problems/unique-number-of-occurrences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1207 - Unique Number of Occurrences (Easy)
 *
 * Given an array of integers arr, return true if the number of occurrences of each value in the array is
 * unique or false otherwise.
 *
 * Example 1:
 *
 * Input: arr = [1,2,2,1,1,3]
 * Output: true
 * Explanation: The value 1 has 3 occurrences, 2 has 2 and 3 has 1. No two values have the same number of
 * occurrences.
 *
 * Example 2:
 *
 * Input: arr = [1,2]
 * Output: false
 *
 * Example 3:
 *
 * Input: arr = [-3,0,1,-3,1,1,1,-3,10,0]
 * Output: true
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 1000
 *
 * - -1000 <= arr[i] <= 1000
 */
public class Solution1207_UniqueNumberOfOccurrences_Approach1 {
    public boolean uniqueOccurrences(int[] arr) {
        int[] freq = new int[2001];
        for(int c : arr) {
            freq[c+1000]++;
        }
        HashSet<Integer> f = new HashSet<>();
        for(int c : freq) {
            if(c == 0) continue;
            if(!f.add(c)) return false;
        }
        return true;
    }
}
