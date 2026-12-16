package leetcode.strings.lc_2062_count_vowel_substrings_of_a_string.java;

// Problem: Count Vowel Substrings of a String
// Approach 1/1: Java | Sliding Window | Explained
// Source: https://leetcode.com/problems/count-vowel-substrings-of-a-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2062 - Count Vowel Substrings of a String (Easy)
 *
 * A substring is a contiguous (non-empty) sequence of characters within a string.
 *
 * A vowel substring is a substring that only consists of vowels ('a', 'e', 'i', 'o', and 'u') and has all
 * five vowels present in it.
 *
 * Given a string word, return the number of vowel substrings in word.
 *
 * Example 1:
 *
 * Input: word = "aeiouu"
 * Output: 2
 * Explanation: The vowel substrings of word are as follows (underlined):
 * - "aeiouu"
 * - "aeiouu"
 *
 * Example 2:
 *
 * Input: word = "unicornarihan"
 * Output: 0
 * Explanation: Not all 5 vowels are present, so there are no vowel substrings.
 *
 * Example 3:
 *
 * Input: word = "cuaieuouac"
 * Output: 7
 * Explanation: The vowel substrings of word are as follows (underlined):
 * - "cuaieuouac"
 * - "cuaieuouac"
 * - "cuaieuouac"
 * - "cuaieuouac"
 * - "cuaieuouac"
 * - "cuaieuouac"
 * - "cuaieuouac"
 *
 * Constraints:
 *
 * - 1 <= word.length <= 100
 *
 * - word consists of lowercase English letters only.
 */
public class Solution2062_CountVowelSubstringsOfAString {
    public int countVowelSubstrings(String word) {
    	var totalSubs = 0;
    	var lastConsonant = -1;
    	var lastIndex = new HashMap<>(Map.of('a', -1,
    										 'e', -1,
    										 'i', -1,
    										 'o', -1,
    										 'u', -1));
    
    	for (var i = 0; i < word.length(); i++) {
    		var ch = word.charAt(i);
    
    		if (lastIndex.containsKey(ch)) {
    			lastIndex.put(ch, i);
    			var firstVowel = Collections.min(lastIndex.values());
    			var subs = firstVowel - lastConsonant;
    
    			// the first condition checks whether all 5 vowels have been seen in this window
    			// the second condition checks whether the first vowel in the window occurs after the last consonant seen
    			// Although in the presence of second condition, the first condition is redundant, I've still kept it for a better understanding
    			if (firstVowel != -1 && subs > 0) 
    				totalSubs += subs;
    		} else {
    			lastConsonant = i;
    		}
    	}
    
    	return totalSubs;
    }
}
