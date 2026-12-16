package leetcode.strings.lc_0884_uncommon_words_from_two_sentences.java;

// Problem: Uncommon Words from Two Sentences
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/uncommon-words-from-two-sentences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #884 - Uncommon Words from Two Sentences (Easy)
 *
 * A sentence is a string of single-space separated words where each word consists only of lowercase letters.
 *
 * A word is uncommon if it appears exactly once in one of the sentences, and does not appear in the other
 * sentence.
 *
 * Given two sentences s1 and s2, return a list of all the uncommon words. You may return the answer in any
 * order.
 *
 * Example 1:
 *
 * Input: s1 = "this apple is sweet", s2 = "this apple is sour"
 *
 * Output: ["sweet","sour"]
 *
 * Explanation:
 *
 * The word "sweet" appears only in s1, while the word "sour" appears only in s2.
 *
 * Example 2:
 *
 * Input: s1 = "apple apple", s2 = "banana"
 *
 * Output: ["banana"]
 *
 * Constraints:
 *
 * - 1 <= s1.length, s2.length <= 200
 *
 * - s1 and s2 consist of lowercase English letters and spaces.
 *
 * - s1 and s2 do not have leading or trailing spaces.
 *
 * - All the words in s1 and s2 are separated by a single space.
 */
public class Solution0884_UncommonWordsFromTwoSentences {

    public String[] uncommonFromSentences(String A, String B) {
        Map<String, Integer> count = new HashMap();
        for (String word : A.split(" ")) count.put(
            word,
            count.getOrDefault(word, 0) + 1
        );
        for (String word : B.split(" ")) count.put(
            word,
            count.getOrDefault(word, 0) + 1
        );

        List<String> ans = new LinkedList();
        for (String word : count.keySet()) if (count.get(word) == 1) ans.add(
            word
        );

        return ans.toArray(new String[ans.size()]);
    }
}
