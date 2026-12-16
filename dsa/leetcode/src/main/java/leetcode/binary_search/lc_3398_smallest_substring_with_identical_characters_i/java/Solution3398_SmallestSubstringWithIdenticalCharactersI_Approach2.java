package leetcode.binary_search.lc_3398_smallest_substring_with_identical_characters_i.java;

// Problem: Smallest Substring With Identical Characters I
// Approach 2/3: Java | full explanation and easy to understand
// Source: https://leetcode.com/problems/smallest-substring-with-identical-characters-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3398 - Smallest Substring With Identical Characters I (Hard)
 *
 * You are given a binary string s of length n and an integer numOps.
 *
 * You are allowed to perform the following operation on s at most numOps times:
 *
 * - Select any index i (where 0 <= i < n) and flip s[i]. If s[i] == '1', change s[i] to '0' and vice versa.
 *
 * You need to minimize the length of the longest substring of s such that all the characters in the
 * substring are identical.
 *
 * Return the minimum length after the operations.
 *
 * Example 1:
 *
 * Input: s = "000001", numOps = 1
 *
 * Output: 2
 *
 * Explanation:
 *
 * By changing s[2] to '1', s becomes "001001". The longest substrings with identical characters are s[0..1]
 * and s[3..4].
 *
 * Example 2:
 *
 * Input: s = "0000", numOps = 2
 *
 * Output: 1
 *
 * Explanation:
 *
 * By changing s[0] and s[2] to '1', s becomes "1010".
 *
 * Example 3:
 *
 * Input: s = "0101", numOps = 0
 *
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= n == s.length <= 1000
 *
 * - s consists only of '0' and '1'.
 *
 * - 0 <= numOps <= n
 */
public class Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2 {
    public int minLength(String s, int numOps) {
        int n = s.length();
        int start = 1, end = n, ans = n;
        while(start <= end) {
            int mid = start + (end - start) / 2;
            if(isValid(s, numOps, mid)) {
                end = mid - 1;
                ans = mid;
            }else start = mid + 1;
        }

        return ans;
    }

    private boolean isValid(String s, int numOps, int mid) {
        if(mid == 1) return check(s, numOps, '0') || check(s, numOps, '1');

        int count = 0;
        for(int i = 0, last = -1; i < s.length(); i++) {
            if(s.charAt(i) == last) count++;
            else {
                numOps -= count/(mid + 1);
                last = s.charAt(i);
                count = 1;
            }
        }
        if(count > mid) numOps -= count/(mid + 1);
        return numOps >= 0;
    }

    private boolean check(String s, int numOps, char startChar) {
        for(int i = 0; i < s.length(); i++) {
            if(startChar == s.charAt(i)) numOps--;
            startChar = (startChar == '0') ? '1' : '0';
        }

        return numOps >= 0;
    }

}
