package leetcode.strings.lc_0804_unique_morse_code_words.java;

// Problem: Unique Morse Code Words
// Approach 2/3: 😼Binary Trie vs Hashing: Important Data Structure in Java & Python
// Source: https://leetcode.com/problems/unique-morse-code-words/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #804 - Unique Morse Code Words (Easy)
 *
 * International Morse Code defines a standard encoding where each letter is mapped to a series of dots and
 * dashes, as follows:
 *
 * - 'a' maps to ".-",
 *
 * - 'b' maps to "-...",
 *
 * - 'c' maps to "-.-.", and so on.
 *
 * For convenience, the full table for the 26 letters of the English alphabet is given below:
 *
 * [".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-
 * ",".-.","...","-","..-","...-",".--","-..-","-.--","--.."]
 *
 * Given an array of strings words where each word can be written as a concatenation of the Morse code of
 * each letter.
 *
 * - For example, "cab" can be written as "-.-..--...", which is the concatenation of "-.-.", ".-", and
 * "-...". We will call such a concatenation the transformation of a word.
 *
 * Return the number of different transformations among all words we have.
 *
 * Example 1:
 *
 * Input: words = ["gin","zen","gig","msg"]
 * Output: 2
 * Explanation: The transformation of each word is:
 * "gin" -> "--...-."
 * "zen" -> "--...-."
 * "gig" -> "--...--."
 * "msg" -> "--...--."
 * There are 2 different transformations: "--...-." and "--...--.".
 *
 * Example 2:
 *
 * Input: words = ["a"]
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= words.length <= 100
 *
 * - 1 <= words[i].length <= 12
 *
 * - words[i] consists of lowercase English letters.
 */
public class Solution0804_UniqueMorseCodeWords_Approach2 {
    private static final String[] MORSE = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};

    public int uniqueMorseRepresentations(String[] words) {
        // Intuition: equal transformations collapse into one set entry
        Set<String> seen = new HashSet<>();
        for (String word : words) {
            StringBuilder sb = new StringBuilder();
            for (char c : word.toCharArray()) {
                sb.append(MORSE[c - 'a']);
            }
            seen.add(sb.toString());
        }
        return seen.size();
    }
}
