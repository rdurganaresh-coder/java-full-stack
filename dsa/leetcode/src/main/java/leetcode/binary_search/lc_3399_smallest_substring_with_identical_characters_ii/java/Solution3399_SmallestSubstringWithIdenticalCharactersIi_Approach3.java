package leetcode.binary_search.lc_3399_smallest_substring_with_identical_characters_ii.java;

// Problem: Smallest Substring With Identical Characters II
// Approach 3/3: JAVA Implementation | Accepted✅ | Beats 100% in Runtime & Memory 🔥
// Source: https://leetcode.com/problems/smallest-substring-with-identical-characters-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3399 - Smallest Substring With Identical Characters II (Hard)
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
 * - 1 <= n == s.length <= 10^5
 *
 * - s consists only of '0' and '1'.
 *
 * - 0 <= numOps <= n
 */
public class Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3 {
    private int check(List<Integer> gp, int m) {
        int res = 0;
        for (int x : gp) {
            if (x <= m) continue;
            res += x / (m + 1);
        }
        return res;
    }

    public int minLength(String s, int numOps) {
        int n = s.length();
        int a1 = 0, a2 = 0;
        String ok = "01";
        List<Integer> gp = new ArrayList<>();
        char prev = s.charAt(0);
        int curr = 0;
        int ans = 0;

        // Calculate `a1`, `a2`, and `gp` groups
        for (int i = 0; i < n; i++) {
            a1 += (s.charAt(i) != ok.charAt(i % 2)) ? 1 : 0;
            a2 += (s.charAt(i) != ok.charAt((i % 2) ^ 1)) ? 1 : 0;
            if (prev != s.charAt(i)) {
                gp.add(curr);
                curr = 0;
            }
            curr++;
            ans = Math.max(ans, curr);
            prev = s.charAt(i);
        }
        gp.add(curr);

        // If either `a1` or `a2` is less than or equal to `numOps`, return 1
        if (a1 <= numOps || a2 <= numOps) {
            return 1;
        }

        // Binary search to find the minimum length
        int l = 2, r = ans;
        while (l <= r) {
            int m = (l + r) / 2;
            int bruh = check(gp, m);
            if (bruh <= numOps) {
                ans = m;
                r = m - 1;
            } else {
                l = m + 1;
            }
        }
        return ans;
    }
}
