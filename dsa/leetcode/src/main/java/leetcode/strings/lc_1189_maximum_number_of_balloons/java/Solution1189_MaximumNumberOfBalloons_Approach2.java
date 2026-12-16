package leetcode.strings.lc_1189_maximum_number_of_balloons.java;

// Problem: Maximum Number of Balloons
// Approach 2/3: 3 Approaches (Brute force→ Better → Optimal) | Optimized Time & Space Solutions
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
public class Solution1189_MaximumNumberOfBalloons_Approach2 {
    public int maxNumberOfBalloons(String text) {
        char[] arr = text.toCharArray();
        int ans = 0;

        while (true) {
            String word = "balloon";

            for (char c : word.toCharArray()) {
                boolean found = false;

                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] == c) {
                        arr[i] = '#';
                        found = true;
                        break;
                    }
                }

                if (!found) return ans;
            }

            ans++;
        }
    }
}
