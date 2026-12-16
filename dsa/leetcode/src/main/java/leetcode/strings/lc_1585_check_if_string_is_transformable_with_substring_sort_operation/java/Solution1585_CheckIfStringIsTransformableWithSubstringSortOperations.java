package leetcode.strings.lc_1585_check_if_string_is_transformable_with_substring_sort_operation.java;

// Problem: Check If String Is Transformable With Substring Sort Operations
// Approach 1/1: Java solution - swapping the digits 
// Source: https://leetcode.com/problems/check-if-string-is-transformable-with-substring-sort-operations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1585 - Check If String Is Transformable With Substring Sort Operations (Hard)
 *
 * Given two strings s and t, transform string s into string t using the following operation any number of times:
 *
 * - Choose a non-empty substring in s and sort it in place so the characters are in ascending order.
 *
 * - For example, applying the operation on the underlined substring in "14234" results in "12344".
 *
 * Return true if it is possible to transform s into t. Otherwise, return false.
 *
 * A substring is a contiguous sequence of characters within a string.
 *
 * Example 1:
 *
 * Input: s = "84532", t = "34852"
 * Output: true
 * Explanation: You can transform s into t using the following sort operations:
 * "84532" (from index 2 to 3) -> "84352"
 * "84352" (from index 0 to 2) -> "34852"
 *
 * Example 2:
 *
 * Input: s = "34521", t = "23415"
 * Output: true
 * Explanation: You can transform s into t using the following sort operations:
 * "34521" -> "23451"
 * "23451" -> "23415"
 *
 * Example 3:
 *
 * Input: s = "12345", t = "12435"
 * Output: false
 *
 * Constraints:
 *
 * - s.length == t.length
 *
 * - 1 <= s.length <= 10^5
 *
 * - s and t consist of only digits.
 */
public class Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations {
    public boolean isTransformable(String s, String t) {
        List<List<Integer>> occ = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            occ.add(new LinkedList<>());
        }

        for (int i = 0; i < t.length(); i++) {
            occ.get(s.charAt(i) - '0').add(i);
        }

        for (int i = 0; i < s.length(); i++) {
            int target = t.charAt(i) - '0';

            if (occ.get(target).isEmpty()) return false;
            int targetIdx = occ.get(target).removeFirst();
            for (int j = 0; j < 10; j++) {
                if (!occ.get(j).isEmpty() && j < target && occ.get(j).getFirst() < targetIdx) {
                    return false;
                }
            }
        }
        return true;
    }
}
