package leetcode.backtracking.lc_0816_ambiguous_coordinates.java;

// Problem: Ambiguous Coordinates
// Approach 2/2: JAVA CODE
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
public class Solution0816_AmbiguousCoordinates_Approach2 {
    public List<String> ambiguousCoordinates(String s) {
        List<String> result = new ArrayList<>();
        String digits = s.substring(1, s.length() - 1);
        
        for (int i = 1; i < digits.length(); i++) {
            String leftPart = digits.substring(0, i);
            String rightPart = digits.substring(i);
            List<String> leftOptions = generateValid(leftPart);
            List<String> rightOptions = generateValid(rightPart);
            
            for (String l : leftOptions) {
                for (String r : rightOptions) {
                    result.add("(" + l + ", " + r + ")");
                }
            }
        }
        return result;
    }
    
    private List<String> generateValid(String s) {
        List<String> res = new ArrayList<>();
        if (s.length() == 1 || s.charAt(0) != '0') {
            res.add(s);
        } else if (s.equals("0")) {
            res.add("0");
        }
        for (int i = 1; i < s.length(); i++) {
            String left = s.substring(0, i);
            String right = s.substring(i);
            if ((left.length() > 1 && left.startsWith("0")) || right.endsWith("0")) continue;
            res.add(left + "." + right);
        }
        return res;
    }
    
    public static void main(String[] args) {
        Solution sol = new Solution0816_AmbiguousCoordinates_Approach2();
        System.out.println(sol.ambiguousCoordinates("(123)"));      // ["(1, 2.3)","(1, 23)","(1.2, 3)","(12, 3)"]
        System.out.println(sol.ambiguousCoordinates("(0123)"));     // ["(0, 1.23)","(0, 12.3)","(0, 123)","(0.1, 2.3)","(0.1, 23)","(0.12, 3)"]
        System.out.println(sol.ambiguousCoordinates("(00011)"));    // ["(0, 0.011)","(0.001, 1)"]
    }
}
