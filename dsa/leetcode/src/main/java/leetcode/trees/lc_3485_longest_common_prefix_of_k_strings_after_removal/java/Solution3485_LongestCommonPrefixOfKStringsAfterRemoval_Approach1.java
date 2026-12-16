package leetcode.trees.lc_3485_longest_common_prefix_of_k_strings_after_removal.java;

// Problem: Longest Common Prefix of K Strings After Removal
// Approach 1/3: Precomputations + BS
// Source: https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3485 - Longest Common Prefix of K Strings After Removal (Hard)
 *
 * You are given an array of strings words and an integer k.
 *
 * For each index i in the range [0, words.length - 1], find the length of the longest common prefix among
 * any k strings (selected at distinct indices) from the remaining array after removing the i^th element.
 *
 * Return an array answer, where answer[i] is the answer for i^th element. If removing the i^th element
 * leaves the array with fewer than k strings, answer[i] is 0.
 *
 * Example 1:
 *
 * Input: words = ["jump","run","run","jump","run"], k = 2
 *
 * Output: [3,4,4,3,4]
 *
 * Explanation:
 *
 * - Removing index 0 ("jump"):
 *
 * - words becomes: ["run", "run", "jump", "run"]. "run" occurs 3 times. Choosing any two gives the longest
 * common prefix "run" (length 3).
 *
 * - Removing index 1 ("run"):
 *
 * - words becomes: ["jump", "run", "jump", "run"]. "jump" occurs twice. Choosing these two gives the
 * longest common prefix "jump" (length 4).
 *
 * - Removing index 2 ("run"):
 *
 * - words becomes: ["jump", "run", "jump", "run"]. "jump" occurs twice. Choosing these two gives the
 * longest common prefix "jump" (length 4).
 *
 * - Removing index 3 ("jump"):
 *
 * - words becomes: ["jump", "run", "run", "run"]. "run" occurs 3 times. Choosing any two gives the longest
 * common prefix "run" (length 3).
 *
 * - Removing index 4 ("run"):
 *
 * - words becomes: ["jump", "run", "run", "jump"]. "jump" occurs twice. Choosing these two gives the
 * longest common prefix "jump" (length 4).
 *
 * Example 2:
 *
 * Input: words = ["dog","racer","car"], k = 2
 *
 * Output: [0,0,0]
 *
 * Explanation:
 *
 * - Removing any index results in an answer of 0.
 *
 * Constraints:
 *
 * - 1 <= k <= words.length <= 10^5
 *
 * - 1 <= words[i].length <= 10^4
 *
 * - words[i] consists of lowercase English letters.
 *
 * - The sum of words[i].length is smaller than or equal 10^5.
 */
public class Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1 {
    static final long BASE = 131L;
    public int[] longestCommonPrefix(String[] words, int k) {
        int n = words.length;
        int[] ans = new int[n];
        int mxLen = 0;
        for (String word : words) {
            mxLen = Math.max(mxLen, word.length());
        }

        Map<Long, Integer>[] freq = new Map[mxLen+1];
        for (int i = 0; i <= mxLen; i++) freq[i] = new HashMap<>();
        for (String word : words) {
            long hash = 0;
            for (int i = 0; i < word.length(); i++) {
                hash = hash * BASE + (word.charAt(i) - 'a' + 1);
                int d = i+1;
                freq[d].put(hash, freq[d].getOrDefault(hash, 0) + 1);
            }
        }
        int[] bestFreq = new int[mxLen+1];
        int[] secFreq = new int[mxLen+1];
        long[] bestHash = new long[mxLen+1];
        for (int d = 1; d <= mxLen; d++) {
            for (Map.Entry<Long, Integer> entry : freq[d].entrySet()) {
                int f = entry.getValue();
                long h = entry.getKey();
                if (f > bestFreq[d]) {
                    secFreq[d] = bestFreq[d];
                    bestFreq[d] = f;
                    bestHash[d] = h;
                } else if (f > secFreq[d]) {
                    secFreq[d] = f;
                }
            }
        }
        long[][] prefixHashes = new long[n][];
        for (int i = 0; i < n; i++) {
            String word = words[i];
            int len = word.length();
            prefixHashes[i] = new long[len+1];
            for (int j = 0; j < len; j++) {
                prefixHashes[i][j+1] = prefixHashes[i][j] * BASE + (word.charAt(j) - 'a' + 1);
            }
        }
        for (int i = 0; i < n; i++) {
            String word = words[i];
            int len = word.length();
            int lo = 0, hi = mxLen+1;
            while (lo + 1 < hi) {
                int mid = (lo + hi) / 2;
                int cur;
                if (mid <= len && prefixHashes[i][mid] == bestHash[mid])
                    cur = Math.max(bestFreq[mid] - 1, secFreq[mid]);
                else
                    cur = bestFreq[mid];
                if (cur < k) hi = mid;
                else lo = mid;
            }
            ans[i] = lo;
        }
        return ans;
    }
}
