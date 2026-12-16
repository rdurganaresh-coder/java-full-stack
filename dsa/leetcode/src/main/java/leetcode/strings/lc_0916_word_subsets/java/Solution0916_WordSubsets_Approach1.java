package leetcode.strings.lc_0916_word_subsets.java;

// Problem: Word Subsets
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/word-subsets/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #916 - Word Subsets (Medium)
 *
 * You are given two string arrays words1 and words2.
 *
 * A string b is a subset of string a if every letter in b occurs in a including multiplicity.
 *
 * - For example, "wrr" is a subset of "warrior" but is not a subset of "world".
 *
 * A string a from words1 is universal if for every string b in words2, b is a subset of a.
 *
 * Return an array of all the universal strings in words1. You may return the answer in any order.
 *
 * Example 1:
 *
 * Input: words1 = ["amazon","apple","facebook","google","leetcode"], words2 = ["e","o"]
 *
 * Output: ["facebook","google","leetcode"]
 *
 * Example 2:
 *
 * Input: words1 = ["amazon","apple","facebook","google","leetcode"], words2 = ["lc","eo"]
 *
 * Output: ["leetcode"]
 *
 * Example 3:
 *
 * Input: words1 = ["acaac","cccbb","aacbb","caacc","bcbbb"], words2 = ["c","cc","b"]
 *
 * Output: ["cccbb"]
 *
 * Constraints:
 *
 * - 1 <= words1.length, words2.length <= 10^4
 *
 * - 1 <= words1[i].length, words2[i].length <= 10
 *
 * - words1[i] and words2[i] consist only of lowercase English letters.
 *
 * - All the strings of words1 are unique.
 */
public class Solution0916_WordSubsets_Approach1 {

    public List<String> wordSubsets(String[] words1, String[] words2) {
        int[] bmax = count("");
        for (String b : words2) {
            int[] bCount = count(b);
            for (int i = 0; i < 26; ++i) bmax[i] = Math.max(bmax[i], bCount[i]);
        }

        List<String> ans = new ArrayList();
        search: for (String a : words1) {
            int[] aCount = count(a);
            for (int i = 0; i < 26; ++i) if (
                aCount[i] < bmax[i]
            ) continue search;
            ans.add(a);
        }

        return ans;
    }

    public int[] count(String S) {
        int[] ans = new int[26];
        for (char c : S.toCharArray()) ans[c - 'a']++;
        return ans;
    }
}
