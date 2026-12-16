package leetcode.two_pointers.lc_1455_check_if_a_word_occurs_as_a_prefix_of_any_word_in_a_sentence.java;

// Problem: Check If a Word Occurs As a Prefix of Any Word in a Sentence
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/check-if-a-word-occurs-as-a-prefix-of-any-word-in-a-sentence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1455 - Check If a Word Occurs As a Prefix of Any Word in a Sentence (Easy)
 *
 * Given a sentence that consists of some words separated by a single space, and a searchWord, check if
 * searchWord is a prefix of any word in sentence.
 *
 * Return the index of the word in sentence (1-indexed) where searchWord is a prefix of this word. If
 * searchWord is a prefix of more than one word, return the index of the first word (minimum index). If
 * there is no such word return -1.
 *
 * A prefix of a string s is any leading contiguous substring of s.
 *
 * Example 1:
 *
 * Input: sentence = "i love eating burger", searchWord = "burg"
 * Output: 4
 * Explanation: "burg" is prefix of "burger" which is the 4th word in the sentence.
 *
 * Example 2:
 *
 * Input: sentence = "this problem is an easy problem", searchWord = "pro"
 * Output: 2
 * Explanation: "pro" is prefix of "problem" which is the 2nd and the 6th word in the sentence, but we
 * return 2 as it's the minimal index.
 *
 * Example 3:
 *
 * Input: sentence = "i am tired", searchWord = "you"
 * Output: -1
 * Explanation: "you" is not a prefix of any word in the sentence.
 *
 * Constraints:
 *
 * - 1 <= sentence.length <= 100
 *
 * - 1 <= searchWord.length <= 10
 *
 * - sentence consists of lowercase English letters and spaces.
 *
 * - searchWord consists of lowercase English letters.
 */
public class Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2 {

    public int isPrefixOfWord(String sentence, String searchWord) {
        // Check for invalid input
        if (
            sentence == null ||
            searchWord == null ||
            searchWord.length() > sentence.length()
        ) {
            return -1;
        }

        // Initialize the word position counter
        int currentWordPosition = 1;
        // Initialize the current index in the sentence
        int currentIndex = 0;
        // Get the length of the sentence
        int sentenceLength = sentence.length();

        // Loop through the sentence
        while (currentIndex < sentenceLength) {
            // Skip leading spaces
            while (
                currentIndex < sentenceLength &&
                sentence.charAt(currentIndex) == ' '
            ) {
                currentWordPosition++;
                while (
                    currentIndex < sentenceLength &&
                    sentence.charAt(currentIndex) == ' '
                ) {
                    currentIndex++;
                }
            }

            // Check if the current word starts with searchWord
            int matchCount = 0;
            while (
                currentIndex < sentenceLength &&
                matchCount < searchWord.length() &&
                sentence.charAt(currentIndex) == searchWord.charAt(matchCount)
            ) {
                currentIndex++;
                matchCount++;
            }

            // If the entire searchWord matches, return the current word position
            if (matchCount == searchWord.length()) {
                return currentWordPosition;
            }

            // Move to the end of the current word
            while (
                currentIndex < sentenceLength &&
                sentence.charAt(currentIndex) != ' '
            ) {
                currentIndex++;
            }
        }

        // If no match is found, return -1
        return -1;
    }
}
