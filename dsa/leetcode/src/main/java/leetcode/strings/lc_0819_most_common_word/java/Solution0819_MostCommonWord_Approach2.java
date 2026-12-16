package leetcode.strings.lc_0819_most_common_word.java;

// Problem: Most Common Word
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/most-common-word/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #819 - Most Common Word (Easy)
 *
 * Given a string paragraph and a string array of the banned words banned, return the most frequent word
 * that is not banned. It is guaranteed there is at least one word that is not banned, and that the answer
 * is unique.
 *
 * The words in paragraph are case-insensitive and the answer should be returned in lowercase.
 *
 * Note that words can not contain punctuation symbols.
 *
 * Example 1:
 *
 * Input: paragraph = "Bob hit a ball, the hit BALL flew far after it was hit.", banned = ["hit"]
 * Output: "ball"
 * Explanation:
 * "hit" occurs 3 times, but it is a banned word.
 * "ball" occurs twice (and no other word does), so it is the most frequent non-banned word in the paragraph.
 * Note that words in the paragraph are not case sensitive,
 * that punctuation is ignored (even if adjacent to words, such as "ball,"),
 * and that "hit" isn't the answer even though it occurs more because it is banned.
 *
 * Example 2:
 *
 * Input: paragraph = "a.", banned = []
 * Output: "a"
 *
 * Constraints:
 *
 * - 1 <= paragraph.length <= 1000
 *
 * - paragraph consists of English letters, space ' ', or one of the symbols: "!?',;.".
 *
 * - 0 <= banned.length <= 100
 *
 * - 1 <= banned[i].length <= 10
 *
 * - banned[i] consists of only lowercase English letters.
 */
public class Solution0819_MostCommonWord_Approach2 {
    public String mostCommonWord(String paragraph, String[] banned) {

        Set<String> bannedWords = new HashSet();
        for (String word : banned)
            bannedWords.add(word);

        String ans = "";
        int maxCount = 0;
        Map<String, Integer> wordCount = new HashMap();
        StringBuilder wordBuffer = new StringBuilder();
        char[] chars = paragraph.toCharArray();

        for (int p = 0; p < chars.length; ++p) {
            char currChar = chars[p];

            // 1). consume the characters in a word
            if (Character.isLetter(currChar)) {
                wordBuffer.append(Character.toLowerCase(currChar));
                if (p != chars.length - 1)
                    // skip the rest of the processing
                    continue;
            }

            // 2). at the end of one word or at the end of paragraph
            if (wordBuffer.length() > 0) {
                String word = wordBuffer.toString();
                // identify the maximum count while updating the wordCount table.
                if (!bannedWords.contains(word)) {
                    int newCount = wordCount.getOrDefault(word, 0) + 1;
                    wordCount.put(word, newCount);
                    if (newCount > maxCount) {
                        ans = word;
                        maxCount = newCount;
                    }
                }
                // reset the buffer for the next word
                wordBuffer = new StringBuilder();
            }
        }
        return ans;
    }
}
