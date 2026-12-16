package leetcode.strings.lc_2490_circular_sentence.java;

// Problem: Circular Sentence
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/circular-sentence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2490 - Circular Sentence (Easy)
 *
 * A sentence is a list of words that are separated by a single space with no leading or trailing spaces.
 *
 * - For example, "Hello World", "HELLO", "hello world hello world" are all sentences.
 *
 * Words consist of only uppercase and lowercase English letters. Uppercase and lowercase English letters
 * are considered different.
 *
 * A sentence is circular if:
 *
 * - The last character of each word in the sentence is equal to the first character of its next word.
 *
 * - The last character of the last word is equal to the first character of the first word.
 *
 * For example, "leetcode exercises sound delightful", "eetcode", "leetcode eats soul" are all circular
 * sentences. However, "Leetcode is cool", "happy Leetcode", "Leetcode" and "I like Leetcode" are not
 * circular sentences.
 *
 * Given a string sentence, return true if it is circular. Otherwise, return false.
 *
 * Example 1:
 *
 * Input: sentence = "leetcode exercises sound delightful"
 * Output: true
 * Explanation: The words in sentence are ["leetcode", "exercises", "sound", "delightful"].
 * - leetcode's last character is equal to exercises's first character.
 * - exercises's last character is equal to sound's first character.
 * - sound's last character is equal to delightful's first character.
 * - delightful's last character is equal to leetcode's first character.
 * The sentence is circular.
 *
 * Example 2:
 *
 * Input: sentence = "eetcode"
 * Output: true
 * Explanation: The words in sentence are ["eetcode"].
 * - eetcode's last character is equal to eetcode's first character.
 * The sentence is circular.
 *
 * Example 3:
 *
 * Input: sentence = "Leetcode is cool"
 * Output: false
 * Explanation: The words in sentence are ["Leetcode", "is", "cool"].
 * - Leetcode's last character is not equal to is's first character.
 * The sentence is not circular.
 *
 * Constraints:
 *
 * - 1 <= sentence.length <= 500
 *
 * - sentence consist of only lowercase and uppercase English letters and spaces.
 *
 * - The words in sentence are separated by a single space.
 *
 * - There are no leading or trailing spaces.
 */
public class Solution2490_CircularSentence_Approach1 {

    public boolean isCircularSentence(String sentence) {
        // Use the split function to store the words in an array.
        String words[] = sentence.split(" ");
        int n = words.length;

        // Start comparing from the last character of the last word.
        char last = words[n - 1].charAt(words[n - 1].length() - 1);

        for (int i = 0; i < n; i++) {
            // If this character is not equal to the first character of current word, return
            // false.
            if (words[i].charAt(0) != last) return false;
            last = words[i].charAt(words[i].length() - 1);
        }

        return true;
    }
}
