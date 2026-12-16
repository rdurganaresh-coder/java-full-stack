package leetcode.strings.lc_3545_minimum_deletions_for_at_most_k_distinct_characters.java;

// Problem: Minimum Deletions for At Most K Distinct Characters
// Approach 2/3: Simple Solution
// Source: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3545 - Minimum Deletions for At Most K Distinct Characters (Easy)
 *
 * You are given a string s consisting of lowercase English letters, and an integer k.
 *
 * Your task is to delete some (possibly none) of the characters in the string so that the number of
 * distinct characters in the resulting string is at most k.
 *
 * Return the minimum number of deletions required to achieve this.
 *
 * Example 1:
 *
 * Input: s = "abc", k = 2
 *
 * Output: 1
 *
 * Explanation:
 *
 * - s has three distinct characters: 'a', 'b' and 'c', each with a frequency of 1.
 *
 * - Since we can have at most k = 2 distinct characters, remove all occurrences of any one character from
 * the string.
 *
 * - For example, removing all occurrences of 'c' results in at most k distinct characters. Thus, the answer
 * is 1.
 *
 * Example 2:
 *
 * Input: s = "aabb", k = 2
 *
 * Output: 0
 *
 * Explanation:
 *
 * - s has two distinct characters ('a' and 'b') with frequencies of 2 and 2, respectively.
 *
 * - Since we can have at most k = 2 distinct characters, no deletions are required. Thus, the answer is 0.
 *
 * Example 3:
 *
 * Input: s = "yyyzz", k = 1
 *
 * Output: 2
 *
 * Explanation:
 *
 * - s has two distinct characters ('y' and 'z') with frequencies of 3 and 2, respectively.
 *
 * - Since we can have at most k = 1 distinct character, remove all occurrences of any one character from
 * the string.
 *
 * - Removing all 'z' results in at most k distinct characters. Thus, the answer is 2.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 16
 *
 * - 1 <= k <= 16
 *
 * - s consists only of lowercase English letters.
 */
public class Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2 {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        if (map.size() <= k) return 0;
        List<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int count = 0;
        int dst = list.size();
        int i = 0;
        while (dst > k) {
            count += list.get(i);
            i++;
            dst--;
        }
        return count;
    }
}
