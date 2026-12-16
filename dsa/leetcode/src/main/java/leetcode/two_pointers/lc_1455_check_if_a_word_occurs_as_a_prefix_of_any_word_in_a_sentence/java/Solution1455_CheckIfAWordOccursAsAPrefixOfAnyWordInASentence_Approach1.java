package leetcode.two_pointers.lc_1455_check_if_a_word_occurs_as_a_prefix_of_any_word_in_a_sentence.java;

// Problem: Check If a Word Occurs As a Prefix of Any Word in a Sentence
// Approach 1/3: Official Editorial #1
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
public class Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach1 {

    public int isPrefixOfWord(String sentence, String searchWord) {
        // List to store the words from the sentence
        List<String> wordsList = new ArrayList<>();
        // StringBuilder to build the current word
        StringBuilder currentWord = new StringBuilder();

        // Iterate through each character in the sentence
        for (char character : sentence.toCharArray()) {
            if (character != ' ') {
                // Append the character to the current word
                currentWord.append(character);
            } else {
                // If we encounter a space, add the current word to the list
                if (currentWord.length() > 0) {
                    wordsList.add(currentWord.toString());
                    currentWord.setLength(0); // Reset the StringBuilder
                }
            }
        }
        // Add the last word if the sentence doesn't end with a space
        if (currentWord.length() > 0) {
            wordsList.add(currentWord.toString());
        }

        // Iterate through the list of words to find the prefix match
        for (int wordIndex = 0; wordIndex < wordsList.size(); ++wordIndex) {
            String word = wordsList.get(wordIndex);
            if (word.length() >= searchWord.length()) {
                boolean isMatch = true;
                for (
                    int charIndex = 0;
                    charIndex < searchWord.length();
                    ++charIndex
                ) {
                    if (
                        word.charAt(charIndex) != searchWord.charAt(charIndex)
                    ) {
                        isMatch = false;
                        break;
                    }
                }
                if (isMatch) {
                    return wordIndex + 1; // Return 1-based index
                }
            }
        }
        return -1; // Return -1 if no match is found
    }
}
