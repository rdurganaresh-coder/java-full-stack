package leetcode.two_pointers.lc_0942_di_string_match.java;

// Problem: DI String Match
// Approach 2/2: CPP / JAVA / PYTHON ||🫅Greedy ||🫅Two Pointers ||👍100% beats ||😊easy to understand
// Source: https://leetcode.com/problems/di-string-match/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #942 - DI String Match (Easy)
 *
 * A permutation perm of n + 1 integers of all the integers in the range [0, n] can be represented as a
 * string s of length n where:
 *
 * - s[i] == 'I' if perm[i] < perm[i + 1], and
 *
 * - s[i] == 'D' if perm[i] > perm[i + 1].
 *
 * Given a string s, reconstruct the permutation perm and return it. If there are multiple valid
 * permutations perm, return any of them.
 *
 * Example 1:
 *
 * Input: s = "IDID"
 * Output: [0,4,1,3,2]
 *
 * Example 2:
 *
 * Input: s = "III"
 * Output: [0,1,2,3]
 *
 * Example 3:
 *
 * Input: s = "DDI"
 * Output: [3,2,0,1]
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s[i] is either 'I' or 'D'.
 */
public class Solution0942_DiStringMatch_Approach2 {
    public int[] diStringMatch(String s) {
        int n = s.length();
        int[] result = new int[n + 1];
        int low = 0, high = n;
        
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'I') {
                result[i] = low++;
            } else {
                result[i] = high--;
            }
        }
        result[n] = low; // low == high at the end
        return result;
    }
}
