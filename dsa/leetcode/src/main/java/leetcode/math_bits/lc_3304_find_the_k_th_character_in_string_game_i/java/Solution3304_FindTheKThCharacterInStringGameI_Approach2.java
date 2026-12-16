package leetcode.math_bits.lc_3304_find_the_k_th_character_in_string_game_i.java;

// Problem: Find the K-th Character in String Game I
// Approach 2/3: 🧠 Simple explanation for why O(1) 1-liner solution works!
// Source: https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3304 - Find the K-th Character in String Game I (Easy)
 *
 * Alice and Bob are playing a game. Initially, Alice has a string word = "a".
 *
 * You are given a positive integer k.
 *
 * Now Bob will ask Alice to perform the following operation forever:
 *
 * - Generate a new string by changing each character in word to its next character in the English alphabet,
 * and append it to the original word.
 *
 * For example, performing the operation on "c" generates "cd" and performing the operation on "zb"
 * generates "zbac".
 *
 * Return the value of the k^th character in word, after enough operations have been done for word to have
 * at least k characters.
 *
 * Example 1:
 *
 * Input: k = 5
 *
 * Output: "b"
 *
 * Explanation:
 *
 * Initially, word = "a". We need to do the operation three times:
 *
 * - Generated string is "b", word becomes "ab".
 *
 * - Generated string is "bc", word becomes "abbc".
 *
 * - Generated string is "bccd", word becomes "abbcbccd".
 *
 * Example 2:
 *
 * Input: k = 10
 *
 * Output: "c"
 *
 * Constraints:
 *
 * - 1 <= k <= 500
 */
public class Solution3304_FindTheKThCharacterInStringGameI_Approach2 {
    public char findKthCharacter(int k) {
        // convert the 1-based 'k' to a 0-based index
        int index = k - 1;
    
        // calculate the number of set bits
        // this will be the total number of times the character has been incremented
        int increments = 0;
            
        while (index > 0) {
            // find the largest power of 2 less than or equal to the current index
            // this represents the length of the string before the current char was generated
            long p = 1;
            while (p * 2 <= index) {
                p *= 2;
            }
    
            // since we must subtract p to find the parent index, it means our character
            // was in the second half of the string generation
            // so, we count an increment
            increments++;
    
            // subtract the largest power of two from the index
            index -= p;
        }
            
        // calculate the final character
        // start with 'a' and add the number of increments
        // use the modulo to handle the wrap-around from 'z' to 'a'
        // The result of ('a' + int) is an int, so we must cast it back to char
        return (char) ('a' + (increments % 26));
}
