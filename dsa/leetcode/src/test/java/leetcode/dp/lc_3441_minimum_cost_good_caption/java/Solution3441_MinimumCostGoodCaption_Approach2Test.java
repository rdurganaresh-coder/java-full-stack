package leetcode.dp.lc_3441_minimum_cost_good_caption.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3441_MinimumCostGoodCaption_Approach2}.
 * Problem: Minimum Cost Good Caption - https://leetcode.com/problems/minimum-cost-good-caption/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3441_MinimumCostGoodCaption_Approach2Test {

    private final Solution3441_MinimumCostGoodCaption_Approach2 solution = new Solution3441_MinimumCostGoodCaption_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  caption = "cdcd"
        // Output: "cccc"
        String str = "cdcd";
        String expected = "cccc";

        String actual = solution.minCostGoodCaption(str);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  caption = "aca"
        // Output: "aaa"
        String str = "aca";
        String expected = "aaa";

        String actual = solution.minCostGoodCaption(str);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  caption = "bc"
        // Output: ""
        String str = "bc";
        String expected = "";

        String actual = solution.minCostGoodCaption(str);

        assertEquals(expected, actual);
    }
}
