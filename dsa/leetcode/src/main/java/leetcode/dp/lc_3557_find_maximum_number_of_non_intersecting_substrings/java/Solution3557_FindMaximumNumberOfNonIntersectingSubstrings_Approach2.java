package leetcode.dp.lc_3557_find_maximum_number_of_non_intersecting_substrings.java;

// Problem: Find Maximum Number of Non Intersecting Substrings
// Approach 2/3: Greedy O(n) Time O(1) Space No DP | C++, Python , Java
// Source: https://leetcode.com/problems/find-maximum-number-of-non-intersecting-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3557 - Find Maximum Number of Non Intersecting Substrings (Medium)
 *
 * You are given a string word.
 *
 * Return the maximum number of non-intersecting substrings of word that are at least four characters long
 * and start and end with the same letter.
 *
 * Example 1:
 *
 * Input: word = "abcdeafdef"
 *
 * Output: 2
 *
 * Explanation:
 *
 * The two substrings are "abcdea" and "fdef".
 *
 * Example 2:
 *
 * Input: word = "bcdaaaab"
 *
 * Output: 1
 *
 * Explanation:
 *
 * The only substring is "aaaa". Note that we cannot also choose "bcdaaaab" since it intersects with the
 * other substring.
 *
 * Constraints:
 *
 * - 1 <= word.length <= 2 * 10^5
 *
 * - word consists only of lowercase English letters.
 */
public class Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2 {
    public int maxSubstrings(String word) {
        int[] last = new int[26];
        int n = word.length(), res = 0, mask = 0;
        for (int i = 0; i < n; i++){
            int c = word.charAt(i) - 'a';
            if ((mask & (1 << c)) == 0){
                last[c] = i;
                mask |= (1 << c);
            }
            else if (i - last[c] + 1 >= 4){
                res++;
                mask = 0;
            }
        }
        return res;
    }
}
