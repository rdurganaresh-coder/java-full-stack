package leetcode.math_bits.lc_1513_number_of_substrings_with_only_1s.java;

// Problem: Number of Substrings With Only 1s
// Approach 3/3: single loop-> branchless|beats 100%
// Source: https://leetcode.com/problems/number-of-substrings-with-only-1s/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1513 - Number of Substrings With Only 1s (Medium)
 *
 * Given a binary string s, return the number of substrings with all characters 1's. Since the answer may be
 * too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: s = "0110111"
 * Output: 9
 * Explanation: There are 9 substring in total with only 1's characters.
 * "1" -> 5 times.
 * "11" -> 3 times.
 * "111" -> 1 time.
 *
 * Example 2:
 *
 * Input: s = "101"
 * Output: 2
 * Explanation: Substring "1" is shown 2 times in s.
 *
 * Example 3:
 *
 * Input: s = "111111"
 * Output: 21
 * Explanation: Each substring contains only 1's characters.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s[i] is either '0' or '1'.
 */
public class Solution1513_NumberOfSubstringsWithOnly1s_Approach3 {
    public int numSub(String s) {
        final int mod=1000000007;
        long cnt=0, ans=0;
        for(char c: s.toCharArray()){
            ans+=((c-'1') & (cnt*(cnt+1)/2));
            cnt=(('0'-c) & (cnt+1));
        }
        ans+=cnt*(cnt+1)/2;// last one
        return (int)(ans%mod);
    }
}
