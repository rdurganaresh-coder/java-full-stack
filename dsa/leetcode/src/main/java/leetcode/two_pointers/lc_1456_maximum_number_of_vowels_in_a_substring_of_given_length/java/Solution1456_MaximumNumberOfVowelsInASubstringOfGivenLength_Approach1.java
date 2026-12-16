package leetcode.two_pointers.lc_1456_maximum_number_of_vowels_in_a_substring_of_given_length.java;

// Problem: Maximum Number of Vowels in a Substring of Given Length
// Approach 1/2: ✔️ Easiest Solution ✔️ | 🔥 Sliding Window 🔥|
// Source: https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1456 - Maximum Number of Vowels in a Substring of Given Length (Medium)
 *
 * Given a string s and an integer k, return the maximum number of vowel letters in any substring of s with
 * length k.
 *
 * Vowel letters in English are 'a', 'e', 'i', 'o', and 'u'.
 *
 * Example 1:
 *
 * Input: s = "abciiidef", k = 3
 * Output: 3
 * Explanation: The substring "iii" contains 3 vowel letters.
 *
 * Example 2:
 *
 * Input: s = "aeiou", k = 2
 * Output: 2
 * Explanation: Any substring of length 2 contains 2 vowels.
 *
 * Example 3:
 *
 * Input: s = "leetcode", k = 3
 * Output: 2
 * Explanation: "lee", "eet" and "ode" contain 2 vowels.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of lowercase English letters.
 *
 * - 1 <= k <= s.length
 */
public class Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach1 {
    public boolean isVowel(char c){
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
    public int maxVowels(String s, int k) {
        int maxVowel=0;
        int left=0;
        int vowel=0;
        for(int right=0;right<s.length();right++){
            if(isVowel(s.charAt(right)))vowel++;
            if((right-left+1) == k){
                maxVowel=Math.max(maxVowel,vowel);
                if(isVowel(s.charAt(left)))vowel--;
                left++;
            }
        }
        return maxVowel;
    }
}
