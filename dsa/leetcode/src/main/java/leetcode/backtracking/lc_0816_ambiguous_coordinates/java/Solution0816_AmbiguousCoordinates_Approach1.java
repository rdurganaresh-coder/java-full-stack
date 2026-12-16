package leetcode.backtracking.lc_0816_ambiguous_coordinates.java;

// Problem: Ambiguous Coordinates
// Approach 1/2: 🎯 Ambiguous Coordinates — Split, Decimal, Enumerate | O(n²) Time · Beats 99% Memory
// Source: https://leetcode.com/problems/ambiguous-coordinates/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #816 - Ambiguous Coordinates (Medium)
 *
 * We had some 2-dimensional coordinates, like "(1, 3)" or "(2, 0.5)". Then, we removed all commas, decimal
 * points, and spaces and ended up with the string s.
 *
 * - For example, "(1, 3)" becomes s = "(13)" and "(2, 0.5)" becomes s = "(205)".
 *
 * Return a list of strings representing all possibilities for what our original coordinates could have been.
 *
 * Our original representation never had extraneous zeroes, so we never started with numbers like "00",
 * "0.0", "0.00", "1.0", "001", "00.01", or any other number that can be represented with fewer digits.
 * Also, a decimal point within a number never occurs without at least one digit occurring before it, so we
 * never started with numbers like ".1".
 *
 * The final answer list can be returned in any order. All coordinates in the final answer have exactly one
 * space between them (occurring after the comma.)
 *
 * Example 1:
 *
 * Input: s = "(123)"
 * Output: ["(1, 2.3)","(1, 23)","(1.2, 3)","(12, 3)"]
 *
 * Example 2:
 *
 * Input: s = "(0123)"
 * Output: ["(0, 1.23)","(0, 12.3)","(0, 123)","(0.1, 2.3)","(0.1, 23)","(0.12, 3)"]
 * Explanation: 0.0, 00, 0001 or 00.01 are not allowed.
 *
 * Example 3:
 *
 * Input: s = "(00011)"
 * Output: ["(0, 0.011)","(0.001, 1)"]
 *
 * Constraints:
 *
 * - 4 <= s.length <= 12
 *
 * - s[0] == '(' and s[s.length - 1] == ')'.
 *
 * - The rest of s are digits.
 */
public class Solution0816_AmbiguousCoordinates_Approach1 {
    private List<String> helper(String input) {
        List<String> list = new ArrayList<>();
        if (!(input.length() > 1 && input.charAt(0) == '0'))
            list.add(input);
        for (int i = 1; i < input.length(); i++) {
            StringBuilder sb = new StringBuilder(input);
            sb.insert(i, ".");
            if (sb.substring(0, i).length() > 1 && sb.substring(0, i).charAt(0) == '0') continue;
            if (sb.charAt(sb.length() - 1) == '0') continue;
            list.add(sb.toString());
        }
        return list;
    }

    private void backtrack(String str, int start, StringBuilder sb, int seg, List<String> out) {
        if (seg == 2) {
            if (start == str.length()) out.add("(" + sb + ")");
            return;
        }
        for (int i = start; i < str.length(); i++) {
            String segStr = str.substring(start, i + 1);
            if (segStr.length() > 1) {
                for (String s : helper(segStr)) {
                    sb.append(s);
                    if (seg == 0) sb.append(", ");
                    backtrack(str, i + 1, sb, seg + 1, out);
                    sb.setLength(sb.length() - s.length() - (seg == 0 ? 2 : 0));
                }
            } else {
                sb.append(segStr);
                if (seg == 0) sb.append(", ");
                backtrack(str, i + 1, sb, seg + 1, out);
                sb.setLength(sb.length() - segStr.length() - (seg == 0 ? 2 : 0));
            }
        }
    }

    public List<String> ambiguousCoordinates(String s) {
        String digits = s.substring(1, s.length() - 1);
        List<String> result = new ArrayList<>();
        backtrack(digits, 0, new StringBuilder(), 0, result);
        return result;
    }
}
