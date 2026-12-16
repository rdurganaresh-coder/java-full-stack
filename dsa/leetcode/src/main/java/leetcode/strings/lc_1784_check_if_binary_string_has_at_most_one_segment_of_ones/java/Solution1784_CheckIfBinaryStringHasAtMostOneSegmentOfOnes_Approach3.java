package leetcode.strings.lc_1784_check_if_binary_string_has_at_most_one_segment_of_ones.java;

// Problem: Check if Binary String Has at Most One Segment of Ones
// Approach 3/3: B K's Solution (100% Beats || HINT: No Leading Zeros || 1Line Solution)
// Source: https://leetcode.com/problems/check-if-binary-string-has-at-most-one-segment-of-ones/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1784 - Check if Binary String Has at Most One Segment of Ones (Easy)
 *
 * Given a binary string s without leading zeros, return true if s contains at most one contiguous segment
 * of ones. Otherwise, return false.
 *
 * Example 1:
 *
 * Input: s = "1001"
 * Output: false
 * Explanation: The string has two segments of size 1.
 *
 * Example 2:
 *
 * Input: s = "110"
 * Output: true
 *
 * Constraints:
 *
 * - 1 <= s.length <= 100
 *
 * - s[i] is either '0' or '1'.
 *
 * - s[0] is '1'.
 */
public class Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3 {
    public boolean checkOnesSegment(String s) {
        char[] c = s.toCharArray();
        for(int i = 1; i < c.length; i++) {
            if(c[i] == '1' && c[i - 1] == '0') return false;
        }
        return true;
    }
}
