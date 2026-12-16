package leetcode.strings.lc_1784_check_if_binary_string_has_at_most_one_segment_of_ones.java;

// Problem: Check if Binary String Has at Most One Segment of Ones
// Approach 2/3: 🔥Naruto Beats 100% VIDEO - SEE IT VISUALLY 🔥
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
public class Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2 {
    public boolean checkOnesSegment(String s) {
        boolean seenZero = false;

        for(char c : s.toCharArray()) {
            if(c == '0') {
                seenZero = true;
            } else if(seenZero) {
                return false;
            }
        }

        return true;
    }
}
