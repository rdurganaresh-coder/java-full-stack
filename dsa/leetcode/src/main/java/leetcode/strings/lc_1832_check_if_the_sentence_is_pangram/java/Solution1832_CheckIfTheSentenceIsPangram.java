package leetcode.strings.lc_1832_check_if_the_sentence_is_pangram.java;

// Problem: Check if the Sentence Is Pangram
// Approach 1/1: simplest solution you have never seen if you are a beginner[beats 100% of solution check it out
// Source: https://leetcode.com/problems/check-if-the-sentence-is-pangram/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1832 - Check if the Sentence Is Pangram (Easy)
 *
 * A pangram is a sentence where every letter of the English alphabet appears at least once.
 *
 * Given a string sentence containing only lowercase English letters, return true if sentence is a pangram,
 * or false otherwise.
 *
 * Example 1:
 *
 * Input: sentence = "thequickbrownfoxjumpsoverthelazydog"
 * Output: true
 * Explanation: sentence contains at least one of every letter of the English alphabet.
 *
 * Example 2:
 *
 * Input: sentence = "leetcode"
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= sentence.length <= 1000
 *
 * - sentence consists of lowercase English letters.
 */
public class Solution1832_CheckIfTheSentenceIsPangram {
    public boolean checkIfPangram(String sentence) {
        if(sentence.length()<26) return false;
        for(char ch='a';ch<='z';ch++){
            if(sentence.indexOf(ch)<0){
                return false;
            }
         }
        return true;
    }
}
