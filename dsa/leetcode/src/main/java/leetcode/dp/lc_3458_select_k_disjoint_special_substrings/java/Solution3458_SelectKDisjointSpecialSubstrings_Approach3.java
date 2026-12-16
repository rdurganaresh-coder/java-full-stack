package leetcode.dp.lc_3458_select_k_disjoint_special_substrings.java;

// Problem: Select K Disjoint Special Substrings
// Approach 3/3: 🔥 [Greedy + Interval Merging] Find k Disjoint Special Substrings
// Source: https://leetcode.com/problems/select-k-disjoint-special-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3458 - Select K Disjoint Special Substrings (Medium)
 *
 * Given a string s of length n and an integer k, determine whether it is possible to select k disjoint
 * special substrings.
 *
 * A special substring is a substring where:
 *
 * - Any character present inside the substring should not appear outside it in the string.
 *
 * - The substring is not the entire string s.
 *
 * Note that all k substrings must be disjoint, meaning they cannot overlap.
 *
 * Return true if it is possible to select k such disjoint special substrings; otherwise, return false.
 *
 * Example 1:
 *
 * Input: s = "abcdbaefab", k = 2
 *
 * Output: true
 *
 * Explanation:
 *
 * - We can select two disjoint special substrings: "cd" and "ef".
 *
 * - "cd" contains the characters 'c' and 'd', which do not appear elsewhere in s.
 *
 * - "ef" contains the characters 'e' and 'f', which do not appear elsewhere in s.
 *
 * Example 2:
 *
 * Input: s = "cdefdc", k = 3
 *
 * Output: false
 *
 * Explanation:
 *
 * There can be at most 2 disjoint special substrings: "e" and "f". Since k = 3, the output is false.
 *
 * Example 3:
 *
 * Input: s = "abeabe", k = 0
 *
 * Output: true
 *
 * Constraints:
 *
 * - 2 <= n == s.length <= 5 * 10^4
 *
 * - 0 <= k <= 26
 *
 * - s consists only of lowercase English letters.
 */
public class Solution3458_SelectKDisjointSpecialSubstrings_Approach3 {
    public boolean maxSubstringLength(String s, int k) {
        int n = s.length();
        int[] first = new int[26];
        int[] last = new int[26];
        Arrays.fill(first, -1);

        // Step 1: record first and last index of each char
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            if (first[c] == -1) first[c] = i;
            last[c] = i;
        }

        List<int[]> intervals = new ArrayList<>();

        // Step 2: find minimal valid substrings
        for (int c = 0; c < 26; c++) {
            if (first[c] == -1) continue;
            int start = first[c], end = last[c];
            boolean valid = true;
            for (int i = start; i <= end; i++) {
                int d = s.charAt(i) - 'a';
                if (first[d] < start) { // d starts before this substring
                    valid = false;
                    break;
                }
                end = Math.max(end, last[d]); // must extend if needed
            }
            if (valid && (start > 0 || end < n - 1)) { 
                // not entire string
                intervals.add(new int[]{start, end});
            }
        }

        // Step 3: sort intervals by end to choose disjoint
        intervals.sort((a, b) -> Integer.compare(a[1], b[1]));
        int cnt = 0, prevEnd = -1;
        for (int[] inter : intervals) {
            if (inter[0] > prevEnd) {
                cnt++;
                prevEnd = inter[1];
            }
        }

        return cnt >= k;
    }
}
