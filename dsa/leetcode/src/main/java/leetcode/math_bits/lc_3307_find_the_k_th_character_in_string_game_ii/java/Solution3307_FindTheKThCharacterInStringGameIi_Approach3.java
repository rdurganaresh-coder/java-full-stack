package leetcode.math_bits.lc_3307_find_the_k_th_character_in_string_game_ii.java;

// Problem: Find the K-th Character in String Game II
// Approach 3/3: ✅ 100% Beats | Fast and Clear with Iterations in Tables and Step-by-Step Explanations
// Source: https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3307 - Find the K-th Character in String Game II (Hard)
 *
 * Alice and Bob are playing a game. Initially, Alice has a string word = "a".
 *
 * You are given a positive integer k. You are also given an integer array operations, where operations[i]
 * represents the type of the i^th operation.
 *
 * Now Bob will ask Alice to perform all operations in sequence:
 *
 * - If operations[i] == 0, append a copy of word to itself.
 *
 * - If operations[i] == 1, generate a new string by changing each character in word to its next character
 * in the English alphabet, and append it to the original word. For example, performing the operation on "c"
 * generates "cd" and performing the operation on "zb" generates "zbac".
 *
 * Return the value of the k^th character in word after performing all the operations.
 *
 * Note that the character 'z' can be changed to 'a' in the second type of operation.
 *
 * Example 1:
 *
 * Input: k = 5, operations = [0,0,0]
 *
 * Output: "a"
 *
 * Explanation:
 *
 * Initially, word == "a". Alice performs the three operations as follows:
 *
 * - Appends "a" to "a", word becomes "aa".
 *
 * - Appends "aa" to "aa", word becomes "aaaa".
 *
 * - Appends "aaaa" to "aaaa", word becomes "aaaaaaaa".
 *
 * Example 2:
 *
 * Input: k = 10, operations = [0,1,0,1]
 *
 * Output: "b"
 *
 * Explanation:
 *
 * Initially, word == "a". Alice performs the four operations as follows:
 *
 * - Appends "a" to "a", word becomes "aa".
 *
 * - Appends "bb" to "aa", word becomes "aabb".
 *
 * - Appends "aabb" to "aabb", word becomes "aabbaabb".
 *
 * - Appends "bbccbbcc" to "aabbaabb", word becomes "aabbaabbbbccbbcc".
 *
 * Constraints:
 *
 * - 1 <= k <= 10^14
 *
 * - 1 <= operations.length <= 100
 *
 * - operations[i] is either 0 or 1.
 *
 * - The input is generated such that word has at least k characters after all operations.
 */
public class Solution3307_FindTheKThCharacterInStringGameIi_Approach3 {
    public char kthCharacter(long k, int[] operations) {
        int shift = 0; // Keep track of how many times we've shifted the alphabet
        long len = 1;  // The current length of the "word" (starts with just "a")

        // Loop through the operations to find the operation where word gets K or more
        for (int i = 0; i < operations.length; i++) {
            len *= 2; // Each operation doubles the length
            if (len >= k) {
                // If the length is now big enough to contain the kth character...

                // Start going backwards through the operations
                for (int j = i; j >= 0; j--) {
                    long half = len / 2; // Length of the word *before* this operation
                    if (k > half) { // Is the kth character in the *second* half?
                        k -= half;      // Shift k so it references index within this second half
                        if (operations[j] == 1) shift++; // Shift the alphabet +1 if k came from shifted alphabet
                    }
                     //Otherwise the character is in the first half

                    len /= 2; // go back to half length
                }
                break; // Break: K < len, we went as deep as we had to go
            }
        }

        // Calculate result: Applying the total shift from 'a' and use modulo.
        return (char) ((shift % 26) + 'a');
    }
}
