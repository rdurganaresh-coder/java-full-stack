package leetcode.math_bits.lc_2506_count_pairs_of_similar_strings.java;

// Problem: Count Pairs Of Similar Strings
// Approach 1/2: Python3 || set, sort, tuple, Counter   ||   T/S: 92% / 99%
// Source: https://leetcode.com/problems/count-pairs-of-similar-strings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2506 - Count Pairs Of Similar Strings (Easy)
 *
 * You are given a 0-indexed string array words.
 *
 * Two strings are similar if they consist of the same characters.
 *
 * - For example, "abca" and "cba" are similar since both consist of characters 'a', 'b', and 'c'.
 *
 * - However, "abacba" and "bcfd" are not similar since they do not consist of the same characters.
 *
 * Return the number of pairs (i, j) such that 0 <= i < j <= word.length - 1 and the two strings words[i]
 * and words[j] are similar.
 *
 * Example 1:
 *
 * Input: words = ["aba","aabb","abcd","bac","aabc"]
 * Output: 2
 * Explanation: There are 2 pairs that satisfy the conditions:
 * - i = 0 and j = 1 : both words[0] and words[1] only consist of characters 'a' and 'b'.
 * - i = 3 and j = 4 : both words[3] and words[4] only consist of characters 'a', 'b', and 'c'.
 *
 * Example 2:
 *
 * Input: words = ["aabb","ab","ba"]
 * Output: 3
 * Explanation: There are 3 pairs that satisfy the conditions:
 * - i = 0 and j = 1 : both words[0] and words[1] only consist of characters 'a' and 'b'.
 * - i = 0 and j = 2 : both words[0] and words[2] only consist of characters 'a' and 'b'.
 * - i = 1 and j = 2 : both words[1] and words[2] only consist of characters 'a' and 'b'.
 *
 * Example 3:
 *
 * Input: words = ["nba","cba","dba"]
 * Output: 0
 * Explanation: Since there does not exist any pair that satisfies the conditions, we return 0.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 100
 *
 * - 1 <= words[i].length <= 100
 *
 * - words[i] consist of only lowercase English letters.
 */
public class Solution2506_CountPairsOfSimilarStrings_Approach1 {
    public int similarPairs(String[] words) {
        Map<String, Integer> c = new HashMap<>();

        for (String word : words) {
            Set<Character> uniqueChars = new HashSet<>();  // Step 1
            for (char ch : word.toCharArray()) {
                uniqueChars.add(ch);
            }
            List<Character> sortedList = new ArrayList<>(uniqueChars);  // Step 2
            Collections.sort(sortedList);
            StringBuilder sortedWord = new StringBuilder();  
            for (char ch : sortedList) sortedWord.append(ch);
            c.put(sortedWord.toString(), c.getOrDefault(sortedWord.toString(), 0) + 1);  // Step 4
        }

        int ans = 0;
        for (int n : c.values()) {
            ans += n * (n - 1) / 2;  // Step 5
        }

        return ans;
    }
}
