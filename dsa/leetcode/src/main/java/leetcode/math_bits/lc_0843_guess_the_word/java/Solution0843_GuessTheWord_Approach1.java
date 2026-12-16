package leetcode.math_bits.lc_0843_guess_the_word.java;

// Problem: Guess the Word
// Approach 1/2: Java - Minimax Solution - Explained in depth!
// Source: https://leetcode.com/problems/guess-the-word/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #843 - Guess the Word (Hard)
 *
 * You are given an array of unique strings words where words[i] is six letters long. One word of words was
 * chosen as a secret word.
 *
 * You are also given the helper object Master. You may call Master.guess(word) where word is a six-letter-
 * long string, and it must be from words. Master.guess(word) returns:
 *
 * - -1 if word is not from words, or
 *
 * - an integer representing the number of exact matches (value and position) of your guess to the secret word.
 *
 * There is a parameter allowedGuesses for each test case where allowedGuesses is the maximum number of
 * times you can call Master.guess(word).
 *
 * For each test case, you should call Master.guess with the secret word without exceeding the maximum
 * number of allowed guesses. You will get:
 *
 * - "Either you took too many guesses, or you did not find the secret word." if you called Master.guess
 * more than allowedGuesses times or if you did not call Master.guess with the secret word, or
 *
 * - "You guessed the secret word correctly." if you called Master.guess with the secret word with the
 * number of calls to Master.guess less than or equal to allowedGuesses.
 *
 * The test cases are generated such that you can guess the secret word with a reasonable strategy (other
 * than using the bruteforce method).
 *
 * Example 1:
 *
 * Input: secret = "acckzz", words = ["acckzz","ccbazz","eiowzz","abcczz"], allowedGuesses = 10
 * Output: You guessed the secret word correctly.
 * Explanation:
 * master.guess("aaaaaa") returns -1, because "aaaaaa" is not in words.
 * master.guess("acckzz") returns 6, because "acckzz" is secret and has all 6 matches.
 * master.guess("ccbazz") returns 3, because "ccbazz" has 3 matches.
 * master.guess("eiowzz") returns 2, because "eiowzz" has 2 matches.
 * master.guess("abcczz") returns 4, because "abcczz" has 4 matches.
 * We made 5 calls to master.guess, and one of them was the secret, so we pass the test case.
 *
 * Example 2:
 *
 * Input: secret = "hamada", words = ["hamada","khaled"], allowedGuesses = 10
 * Output: You guessed the secret word correctly.
 * Explanation: Since there are two words, you can guess both.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 100
 *
 * - words[i].length == 6
 *
 * - words[i] consist of lowercase English letters.
 *
 * - All the strings of words are unique.
 *
 * - secret exists in words.
 *
 * - 10 <= allowedGuesses <= 30
 */
public class Solution0843_GuessTheWord_Approach1 {
    public void findSecretWord(String[] wordlist, Master master) {
        HashMap<String, Integer> map = new HashMap<>();
        
        // Build similarity map: count how many other words each word matches with (at least 1 position)
        for (int i = 0; i < wordlist.length - 1; i++) {
            for (int j = i + 1; j < wordlist.length; j++) {
                String word1 = wordlist[i];
                String word2 = wordlist[j];
                
                map.putIfAbsent(word1, 0);
                map.putIfAbsent(word2, 0);
                
                if (compare(word1, word2) > 0) {
                    map.put(word1, map.get(word1) + 1);
                    map.put(word2, map.get(word2) + 1);
                }
            }
        }

        // Sort wordlist based on similarity score (descending)
        Arrays.sort(wordlist, (w1, w2) -> map.get(w2) - map.get(w1));

        // Begin guessing
        for (int i = 0; i < wordlist.length; i++) {
            String guess = wordlist[i];
            if (guess.isEmpty()) continue;
            
            int matchCount = master.guess(guess);
            if (matchCount == 6) break;

            filterList(guess, i + 1, matchCount, wordlist);
        }
    }

    // Keep only the words that have the exact same match count with the guessed word
    private void filterList(String word, int start, int expectedMatches, String[] wordlist) {
        for (int i = start; i < wordlist.length; i++) {
            String curr = wordlist[i];
            if (curr.isEmpty()) continue;
            if (compare(word, curr) != expectedMatches) {
                wordlist[i] = "";
            }
        }
    }

    // Count how many characters match in the same position
    private int compare(String w1, String w2) {
        int count = 0;
        for (int i = 0; i < w1.length(); i++) {
            if (w1.charAt(i) == w2.charAt(i)) count++;
        }
        return count;
    }
}
