package leetcode.dp.lc_1255_maximum_score_words_formed_by_letters.java;

// Problem: Maximum Score Words Formed by Letters
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/maximum-score-words-formed-by-letters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1255 - Maximum Score Words Formed by Letters (Hard)
 *
 * Given a list of words, list of  single letters (might be repeating) and score of every character.
 *
 * Return the maximum score of any valid set of words formed by using the given letters (words[i] cannot be
 * used two or more times).
 *
 * It is not necessary to use all characters in letters and each letter can only be used once. Score of
 * letters 'a', 'b', 'c', ... ,'z' is given by score[0], score[1], ... , score[25] respectively.
 *
 * Example 1:
 *
 * Input: words = ["dog","cat","dad","good"], letters = ["a","a","c","d","d","d","g","o","o"], score =
 * [1,0,9,5,0,0,3,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0,0,0,0,0]
 * Output: 23
 * Explanation:
 * Score  a=1, c=9, d=5, g=3, o=2
 * Given letters, we can form the words "dad" (5+1+5) and "good" (3+2+2+5) with a score of 23.
 * Words "dad" and "dog" only get a score of 21.
 *
 * Example 2:
 *
 * Input: words = ["xxxz","ax","bx","cx"], letters = ["z","a","b","c","x","x","x"], score =
 * [4,4,4,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,5,0,10]
 * Output: 27
 * Explanation:
 * Score  a=4, b=4, c=4, x=5, z=10
 * Given letters, we can form the words "ax" (4+5), "bx" (4+5) and "cx" (4+5) with a score of 27.
 * Word "xxxz" only get a score of 25.
 *
 * Example 3:
 *
 * Input: words = ["leetcode"], letters = ["l","e","t","c","o","d"], score =
 * [0,0,1,1,1,0,0,0,0,0,0,1,0,0,1,0,0,0,0,1,0,0,0,0,0,0]
 * Output: 0
 * Explanation:
 * Letter "e" can only be used once.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 14
 *
 * - 1 <= words[i].length <= 15
 *
 * - 1 <= letters.length <= 100
 *
 * - letters[i].length == 1
 *
 * - score.length == 26
 *
 * - 0 <= score[i] <= 10
 *
 * - words[i], letters[i] contains only lower case English letters.
 */
public class Solution1255_MaximumScoreWordsFormedByLetters_Approach3 {
    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        int[] letterCount = new int[26];
        for (char letter : letters) {
            letterCount[letter - 'a'] += 1;
        }
        return backtrack(0, words, score, letterCount);
    }

    private int backtrack(int i, String[] words, int[] score, int[] letterCount) {
        if (i == words.length) {
            return 0;
        }
        int res = backtrack(i + 1, words, score, letterCount);
        String word = words[i];
        if (canFormWord(word, letterCount)) {
            for (char ch : word.toCharArray()) {
                letterCount[ch - 'a'] -= 1;
            }
            res = Math.max(res, getScore(word, score) + backtrack(i + 1, words, score, letterCount));
            for (char ch : word.toCharArray()) {
                letterCount[ch - 'a'] += 1;
            }
        }
        return res;
    }

    private boolean canFormWord(String word, int[] letterCount) {
        int[] wordCount = new int[26];
        for (char ch : word.toCharArray()) {
            wordCount[ch - 'a'] += 1;
        }
        for (int i = 0; i < 26; i++) {
            if (wordCount[i] > letterCount[i]) {
                return false;
            }
        }
        return true;
    }

    private int getScore(String word, int[] score) {
        int total = 0;
        for (char ch : word.toCharArray()) {
            total += score[ch - 'a'];
        }
        return total;
    }
}
