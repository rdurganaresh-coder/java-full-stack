package leetcode.two_pointers.lc_0777_swap_adjacent_in_lr_string.java;

// Problem: Swap Adjacent in LR String
// Approach 1/2: Simple and Easy Explained || aao chill kr k dekhe || java || C++|| python 
// Source: https://leetcode.com/problems/swap-adjacent-in-lr-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #777 - Swap Adjacent in LR String (Medium)
 *
 * In a string composed of 'L', 'R', and 'X' characters, like "RXXLRXRXL", a move consists of either
 * replacing one occurrence of "XL" with "LX", or replacing one occurrence of "RX" with "XR". Given the
 * starting string start and the ending string result, return True if and only if there exists a sequence of
 * moves to transform start to result.
 *
 * Example 1:
 *
 * Input: start = "RXXLRXRXL", result = "XRLXXRRLX"
 * Output: true
 * Explanation: We can transform start to result following these steps:
 * RXXLRXRXL ->
 * XRXLRXRXL ->
 * XRLXRXRXL ->
 * XRLXXRRXL ->
 * XRLXXRRLX
 *
 * Example 2:
 *
 * Input: start = "X", result = "L"
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= start.length <= 10^4
 *
 * - start.length == result.length
 *
 * - Both start and result will only consist of characters in 'L', 'R', and 'X'.
 */
public class Solution0777_SwapAdjacentInLrString_Approach1 {
    public boolean canTransform(String start, String result) {
        int n = start.length();
        int i = 0, j = 0;

        while (i < n || j < n) {
            while (i < n && start.charAt(i) == 'X') i++;
            while (j < n && result.charAt(j) == 'X') j++;

            if ((i == n) ^ (j == n)) return false;

            if (i < n && j < n) {
                char c1 = start.charAt(i);
                char c2 = result.charAt(j);

                if (c1 != c2) return false;
                if (c1 == 'L' && j > i) return false;
                if (c1 == 'R' && j < i) return false;
            }

            i++;
            j++;
        }

        return true;
    }
}
