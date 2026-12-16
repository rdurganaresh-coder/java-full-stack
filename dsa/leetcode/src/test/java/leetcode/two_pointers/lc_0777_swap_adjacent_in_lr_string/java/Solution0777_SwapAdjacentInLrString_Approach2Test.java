package leetcode.two_pointers.lc_0777_swap_adjacent_in_lr_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0777_SwapAdjacentInLrString_Approach2}.
 * Problem: Swap Adjacent in LR String - https://leetcode.com/problems/swap-adjacent-in-lr-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0777_SwapAdjacentInLrString_Approach2Test {

    private final Solution0777_SwapAdjacentInLrString_Approach2 solution = new Solution0777_SwapAdjacentInLrString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  start = "RXXLRXRXL", result = "XRLXXRRLX"
        // Output: true
        String start = "RXXLRXRXL";
        String result = "XRLXXRRLX";
        boolean expected = true;

        boolean actual = solution.canTransform(start, result);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  start = "X", result = "L"
        // Output: false
        String start = "X";
        String result = "L";
        boolean expected = false;

        boolean actual = solution.canTransform(start, result);

        assertEquals(expected, actual);
    }
}
