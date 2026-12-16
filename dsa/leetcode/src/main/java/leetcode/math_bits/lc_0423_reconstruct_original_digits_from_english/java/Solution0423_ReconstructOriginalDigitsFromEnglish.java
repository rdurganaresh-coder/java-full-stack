package leetcode.math_bits.lc_0423_reconstruct_original_digits_from_english.java;

// Problem: Reconstruct Original Digits from English
// Approach 1/1: 100% Beats ❌ You don't understand? You'll understand NOW! ✅
// Source: https://leetcode.com/problems/reconstruct-original-digits-from-english/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #423 - Reconstruct Original Digits from English (Medium)
 *
 * Given a string s containing an out-of-order English representation of digits 0-9, return the digits in
 * ascending order.
 *
 * Example 1:
 *
 * Input: s = "owoztneoer"
 * Output: "012"
 *
 * Example 2:
 *
 * Input: s = "fviefuro"
 * Output: "45"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s[i] is one of the characters ["e","g","f","i","h","o","n","s","r","u","t","w","v","x","z"].
 *
 * - s is guaranteed to be valid.
 */
public class Solution0423_ReconstructOriginalDigitsFromEnglish {
    public String originalDigits(String s) {
        int[] charCount = new int[26];
        for (char c : s.toCharArray()) {
            charCount[c - 'a']++;
        }
        
        int[] digitCount = new int[10];
        
        digitCount[0] = charCount['z' - 'a'];
        digitCount[2] = charCount['w' - 'a'];
        digitCount[4] = charCount['u' - 'a'];
        digitCount[6] = charCount['x' - 'a'];
        digitCount[8] = charCount['g' - 'a'];
        
        digitCount[3] = charCount['h' - 'a'] - digitCount[8];
        digitCount[5] = charCount['f' - 'a'] - digitCount[4];
        digitCount[7] = charCount['s' - 'a'] - digitCount[6];
        
        digitCount[1] = charCount['o' - 'a'] - digitCount[0] - digitCount[2] - digitCount[4];
        digitCount[9] = charCount['i' - 'a'] - digitCount[5] - digitCount[6] - digitCount[8];
        
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < digitCount[i]; j++) {
                result.append(i);
            }
        }
        
        return result.toString();
    }
}
