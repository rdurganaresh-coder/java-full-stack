package leetcode.trees.lc_2213_longest_substring_of_one_repeating_character.java;

// Problem: Longest Substring of One Repeating Character
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/longest-substring-of-one-repeating-character/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2213 - Longest Substring of One Repeating Character (Hard)
 *
 * You are given a 0-indexed string s. You are also given a 0-indexed string queryCharacters of length k and
 * a 0-indexed array of integer indices queryIndices of length k, both of which are used to describe k
 * queries.
 *
 * The i^th query updates the character in s at index queryIndices[i] to the character queryCharacters[i].
 *
 * Return an array lengths of length k where lengths[i] is the length of the longest substring of s
 * consisting of only one repeating character after the i^th query is performed.
 *
 * Example 1:
 *
 * Input: s = "babacc", queryCharacters = "bcb", queryIndices = [1,3,3]
 * Output: [3,3,4]
 * Explanation:
 * - 1^st query updates s = "bbbacc". The longest substring consisting of one repeating character is "bbb"
 * with length 3.
 * - 2^nd query updates s = "bbbccc".
 *   The longest substring consisting of one repeating character can be "bbb" or "ccc" with length 3.
 * - 3^rd query updates s = "bbbbcc". The longest substring consisting of one repeating character is "bbbb"
 * with length 4.
 * Thus, we return [3,3,4].
 *
 * Example 2:
 *
 * Input: s = "abyzz", queryCharacters = "aa", queryIndices = [2,1]
 * Output: [2,3]
 * Explanation:
 * - 1^st query updates s = "abazz". The longest substring consisting of one repeating character is "zz"
 * with length 2.
 * - 2^nd query updates s = "aaazz". The longest substring consisting of one repeating character is "aaa"
 * with length 3.
 * Thus, we return [2,3].
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of lowercase English letters.
 *
 * - k == queryCharacters.length == queryIndices.length
 *
 * - 1 <= k <= 10^5
 *
 * - queryCharacters consists of lowercase English letters.
 *
 * - 0 <= queryIndices[i] < s.length
 */
public class Solution2213_LongestSubstringOfOneRepeatingCharacter_Approach2 {

    public int[] longestRepeating(
        String s,
        String queryCharacters,
        int[] queryIndices
    ) {
        int n = s.length();
        char[] arr = s.toCharArray();
        TreeMap<Integer, Integer> segs = new TreeMap<>();
        TreeMap<Integer, Integer> lens = new TreeMap<>();

        for (int i = 0; i < n; ) {
            int j = i;
            while (j < n && arr[j] == arr[i]) {
                j++;
            }
            segs.put(i, j - 1);
            lens.put(j - i, lens.getOrDefault(j - i, 0) + 1);
            i = j;
        }

        int k = queryIndices.length;
        int[] ans = new int[k];

        for (int q = 0; q < k; q++) {
            int pos = queryIndices[q];
            char ch = queryCharacters.charAt(q);

            if (arr[pos] != ch) {
                int L = segs.floorKey(pos);
                int R = segs.get(L);
                segs.remove(L);
                int oldLen = R - L + 1;
                lens.put(oldLen, lens.get(oldLen) - 1);
                if (lens.get(oldLen) == 0) {
                    lens.remove(oldLen);
                }

                if (L <= pos - 1) {
                    segs.put(L, pos - 1);
                    int len1 = pos - L;
                    lens.put(len1, lens.getOrDefault(len1, 0) + 1);
                }
                if (pos + 1 <= R) {
                    segs.put(pos + 1, R);
                    int len2 = R - pos;
                    lens.put(len2, lens.getOrDefault(len2, 0) + 1);
                }

                int newL = pos,
                    newR = pos;

                Integer rightKey = segs.ceilingKey(pos + 1);
                if (
                    rightKey != null &&
                    rightKey == pos + 1 &&
                    arr[pos + 1] == ch
                ) {
                    int rightR = segs.get(rightKey);
                    int rightLen = rightR - rightKey + 1;
                    lens.put(rightLen, lens.get(rightLen) - 1);
                    if (lens.get(rightLen) == 0) {
                        lens.remove(rightLen);
                    }
                    newR = rightR;
                    segs.remove(rightKey);
                }

                Integer leftKey = segs.floorKey(pos - 1);
                if (leftKey != null) {
                    int leftR = segs.get(leftKey);
                    if (leftR == pos - 1 && arr[pos - 1] == ch) {
                        int leftLen = leftR - leftKey + 1;
                        lens.put(leftLen, lens.get(leftLen) - 1);
                        if (lens.get(leftLen) == 0) {
                            lens.remove(leftLen);
                        }
                        newL = leftKey;
                        segs.remove(leftKey);
                    }
                }

                segs.put(newL, newR);
                int newLen = newR - newL + 1;
                lens.put(newLen, lens.getOrDefault(newLen, 0) + 1);
                arr[pos] = ch;
            }

            ans[q] = lens.lastKey();
        }

        return ans;
    }
}
