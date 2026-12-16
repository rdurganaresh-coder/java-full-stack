package leetcode.math_bits.lc_0843_guess_the_word.java;

// Problem: Guess the Word
// Approach 2/2: Mastering the Secret Word: A Smart Strategy Using Game Theory & Probability! || JAVA SOLUTION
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
public class Solution0843_GuessTheWord_Approach2 {
    public int match(String s1, String s2) {
        int n = s1.length();
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (s1.charAt(i) == s2.charAt(i)) {
                cnt++;
            }
        }
        
        return cnt;
    }

    public void findSecretWord(String[] words, Master master) {
        int n = words.length;
        int idx = (int) (Math.random() * n);
        int val = master.guess(words[idx]);
        if (val == 6) {
            return;
        }

        List<String> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (i == idx) {
                continue;
            }
            int tmp = match(words[idx], words[i]);
            if (tmp == val) {
                list.add(words[i]);
            }
        }

        while (list.size() > 1) {
            int rand = (int) (Math.random() * list.size());
            String selectedWord = list.get(rand);
            val = master.guess(selectedWord);
            if (val == 6) {
                return;
            }

            List<String> newList = new ArrayList<>();
            for (String word : list) {
                if (word.equals(selectedWord)) {
                    continue;
                }
                int tmp = match(selectedWord, word);
                if (tmp == val) {
                    newList.add(word);
                }
            }
            list = newList;
        }
        
        // If one word remains, then it the our final answer so guess it and complete the game sucessfully
        if (list.size() == 1) {
            master.guess(list.get(0));
        }
    }
}
