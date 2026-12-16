package leetcode.strings.lc_0819_most_common_word.java;

// Problem: Most Common Word
// Approach 3/3: 💰 The LAST Explanation You'll Ever Need! | Briefly/Detailed Explanation 💰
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
public class Solution0819_MostCommonWord_Approach3 {
    public String mostCommonWord(String paragraph, String[] banned) {
        // 1. Convert entire paragraph to lowercase for case-insensitive comparison
        //    🔡 Normalize all text to same case!
        String low = paragraph.toLowerCase();
        
        // 2. Split into words using regex that matches non-letter characters
        //    ✂️ Split by anything that's NOT a letter!
        String[] words = low.split("[^a-z]+");
        
        // 3. Initialize result variable
        //    🎯 This will hold our final answer!
        String res = "";

        // 4. Create HashMap to store word frequencies
        //    📊 Track how many times each word appears!
        Map<String, Integer> map = new HashMap<>();
        
        // 5. Process each word from the split array
        //    🔄 Iterate through all extracted words!
        for (String word : words) {
            // 6. Skip empty strings that might result from splitting
            //    🚫 Filter out empty results!
            if (word.isEmpty()) continue; 
            
            // 7. Check if current word is in banned list
            //    ⚠️ Verify word isn't prohibited!
            boolean isBanned = false;
            for (String bannedWord : banned) {
                if (word.equals(bannedWord)) {
                    isBanned = true;
                    break;
                }
            }
            
            // 8. If word is not banned, update its frequency count
            //    ✅ Count only allowed words!
            if (!isBanned) {
                map.put(word, map.getOrDefault(word, 0) + 1);
            }
        }
        
        // 9. Find the word with maximum frequency
        //    🏆 Determine the most common word!
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                res = entry.getKey();
            }
        }

        // 10. Return the most frequent non-banned word
        //     🎉 Mission accomplished!
        return res;
    }
}
