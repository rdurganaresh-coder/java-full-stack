package leetcode.binary_search.lc_3399_smallest_substring_with_identical_characters_ii.java;

// Problem: Smallest Substring With Identical Characters II
// Approach 2/3: Explained thoroughly || Binary Search on length || O(n.logn) || 2ms || 100 % beat runtime & memory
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
public class Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2 {
    static public int minLength(String s, int numOps) {
        char[] arr = s.toCharArray();
        int n = arr.length, start = 2, end = n, mid = 0, ans = n;
        while (start <= end) {
            mid = start + (end - start) / 2;
            boolean can = can(mid, arr, numOps);
            if (can) {
                ans = mid;
                end = mid - 1;
            } else start = mid + 1;
        }
        if (ans == 2 && checkForOne(arr, numOps)) return 1;
        return ans;
    }

    static boolean checkForOne(char[] arr, int opr) {
        int n = arr.length;
        char[] temp1 = new char[n];
        for (int i = 0; i < n; i++) 
            temp1[i] = (i % 2 == 1) ? '0' : '1';
        int cuts = 0;
        for (int i = 0; i < n; i++) if (arr[i] != temp1[i]) cuts++;
        if (cuts <= opr) return true;
        for (int i = 0; i < n; i++)
           temp1[i] = (i % 2 == 0) ? '0' : '1';
        cuts = 0;
        for (int i = 0; i < n; i++) if (arr[i] != temp1[i])  cuts++;
        return cuts <= opr;
    }

    static boolean can(int mid, char[] arr, int k) {
        int cuts = 0, n = arr.length, i = 0;
        while (i < n) {
            char current = arr[i];
            int freq = 0;
            while (i < n && arr[i] == current && freq <= mid) {
                i++;
                freq++;
            }
            if (freq > mid) cuts++;
        }
        return cuts <= k;
    }
}
