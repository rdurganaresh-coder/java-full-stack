package leetcode.dp.lc_3458_select_k_disjoint_special_substrings.java;

// Problem: Select K Disjoint Special Substrings
// Approach 2/3: O(n.log(26)) ~ O(n) || Sorting + Greedy || Must check || Store all char[a-z] start and end index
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
public class Solution3458_SelectKDisjointSpecialSubstrings_Approach2 {
    static public boolean maxSubstringLength(String s, int k) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        int[][] freq = new int[2][26];
        for (int[] is : freq)  Arrays.fill(is, -1);
        
        for (int i = 0; i < n; i++) {
            int x = arr[i] - 97;
            if (freq[0][x] == -1) {
                freq[0][x] = i;
                freq[1][x] = i;
            } else freq[1][x] = i;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[0][i] == -1) continue;
            int max = freq[1][i];
            int min = freq[0][i];
            for (int j = freq[0][i]; j <= max; j++) {
                max = Math.max(max, freq[1][arr[j] - 'a']);
                min = Math.min(min, freq[0][arr[j] - 'a']);
            }
            for (int j = freq[0][i]; j >= min; j--) {
                min = Math.min(min, freq[0][arr[j] - 'a']);
            }
            freq[1][i] = max;
            freq[0][i] = min;
        }

        int[][] temp = new int[2][26];
        int x = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[0][i] != -1) {
                temp[0][x] = freq[0][i];
                temp[1][x] = freq[1][i];
                if (temp[1][x] == -1) temp[1][x] = temp[0][x];
                x++;
            }
        }
        
        int[][] nums = new int[x][2];
        for (int i = 0; i < x; i++) {
            nums[i][0] = temp[0][i];
            nums[i][1] = temp[1][i];
        }

        Arrays.sort(nums,
                (a, b) -> a[0] - b[0]);

        int[][] ans = new int[x][2];
        int y = 0;
        for (int i = 0; i < x; i++) {
            if (y == 0) {
                ans[y][0] = nums[i][0];
                ans[y][1] = nums[i][1];
                y++;
            } else {
                if (ans[y - 1][1] > nums[i][0]) {
                    if (ans[y - 1][1] < nums[i][1]) continue;
                    ans[y - 1][0] = nums[i][0];
                    ans[y - 1][1] = nums[i][1];
                } else {
                    ans[y][0] = nums[i][0];
                    ans[y][1] = nums[i][1];
                    y++;
                }
            }

        }
        if (y >= k) {
            if (k == 1) 
                if (ans[0][0] == 0 && ans[0][1] == n - 1) return false;
            return true;
        }
        return false;
    }
}
