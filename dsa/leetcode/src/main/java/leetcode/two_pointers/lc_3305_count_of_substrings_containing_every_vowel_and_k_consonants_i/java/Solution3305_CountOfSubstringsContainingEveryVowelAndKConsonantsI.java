package leetcode.two_pointers.lc_3305_count_of_substrings_containing_every_vowel_and_k_consonants_i.java;

// Problem: Count of Substrings Containing Every Vowel and K Consonants I
// Approach 1/1: Straight Forward Sliding window (3305 , 3306)
// Source: https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3305 - Count of Substrings Containing Every Vowel and K Consonants I (Medium)
 *
 * You are given a string word and a non-negative integer k.
 *
 * Return the total number of substrings of word that contain every vowel ('a', 'e', 'i', 'o', and 'u') at
 * least once and exactly k consonants.
 *
 * Example 1:
 *
 * Input: word = "aeioqq", k = 1
 *
 * Output: 0
 *
 * Explanation:
 *
 * There is no substring with every vowel.
 *
 * Example 2:
 *
 * Input: word = "aeiou", k = 0
 *
 * Output: 1
 *
 * Explanation:
 *
 * The only substring with every vowel and zero consonants is word[0..4], which is "aeiou".
 *
 * Example 3:
 *
 * Input: word = "ieaouqqieaouqq", k = 1
 *
 * Output: 3
 *
 * Explanation:
 *
 * The substrings with every vowel and one consonant are:
 *
 * - word[0..5], which is "ieaouq".
 *
 * - word[6..11], which is "qieaou".
 *
 * - word[7..12], which is "ieaouq".
 *
 * Constraints:
 *
 * - 5 <= word.length <= 250
 *
 * - word consists only of lowercase English letters.
 *
 * - 0 <= k <= word.length - 5
 */
public class Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI {
    public long countOfSubstrings(String word, int k) {
        int n = word.length();
        long ans = 0; // final answer
        int cons_count = 0; // count of consonants

        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));
        Map<Character, Integer> map = new HashMap<>();

        int l_right = 0, l_left = 0;

        for (int r = 0; r < n; r++) {

            char cr = word.charAt(r);
            if (vowels.contains(cr)) {
                map.put(cr, map.getOrDefault(cr, 0) + 1);
            } else {
                cons_count++;
            }

            // lets make cons_count == k
            while (cons_count > k && l_right < r) {
                char cl = word.charAt(l_right);
                if (vowels.contains(cl)) {
                    int cnt = map.getOrDefault(cl, 0);
                    if (cnt == 1) {
                        map.remove(cl);
                    } else {
                        map.put(cl, cnt - 1);
                    }
                } else {
                    cons_count--;
                }
                l_right++;
                l_left = l_right; // l_left is extreme left at which cons_count == k
            }

            // even if cons_count == k, some vowels at the left side can be removed 
            // l_right is extreme right at which cons_count == k 
            while (cons_count == k && l_right < r) {
                char cl = word.charAt(l_right);
                if (vowels.contains(cl)) {
                    int cnt = map.getOrDefault(cl, 0);
                    if (cnt - 1 > 0) {
                        map.put(cl, cnt - 1);
                        l_right++;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            }

            if (map.size() == 5 && cons_count == k) {
                ans += (l_right - l_left + 1);  // number of substrings between l_right, l_left
            }
        }
        return ans;
    }
}
