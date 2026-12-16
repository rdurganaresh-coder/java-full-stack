package leetcode.strings.lc_1189_maximum_number_of_balloons.java;

// Problem: Maximum Number of Balloons
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/maximum-number-of-balloons/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1189 - Maximum Number of Balloons (Easy)
 *
 * Given a string text, you want to use the characters of text to form as many instances of the word
 * "balloon" as possible.
 *
 * You can use each character in text at most once. Return the maximum number of instances that can be formed.
 *
 * Example 1:
 *
 * Input: text = "nlaebolko"
 * Output: 1
 *
 * Example 2:
 *
 * Input: text = "loonbalxballpoon"
 * Output: 2
 *
 * Example 3:
 *
 * Input: text = "leetcode"
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= text.length <= 10^4
 *
 * - text consists of lower case English letters only.
 *
 * Note: This question is the same as  2287: Rearrange Characters to Make Target String.
 */
public class Solution1189_MaximumNumberOfBalloons_Approach3 {
    public int maxNumberOfBalloons(String text) {
        HashMap<Character, Integer> balloon = new HashMap<>();
        HashMap<Character, Integer> countText = new HashMap<>();
        
        char[] balloonArray = "balloon".toCharArray();
        
        for (char c : balloonArray) {
            if (balloon.containsKey(c)) {
                balloon.put(c,balloon.get(c)+1);
            } else {
                balloon.put(c,1);
            }
        }
        
        char[] countTextArray = text.toCharArray();
        
        for (char c : countTextArray) {
            if (countText.containsKey(c)) {
                countText.put(c,countText.get(c)+1);
            } else {
                countText.put(c,1);
            }
        }
        
        int res = text.length();
        for (Character c : balloon.keySet()) {
            res = Math.min(res,countText.getOrDefault(c,0) / balloon.get(c));
        }
    
        return res;
    }
}
