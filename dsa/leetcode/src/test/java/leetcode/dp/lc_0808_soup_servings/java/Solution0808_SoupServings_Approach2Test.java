package leetcode.dp.lc_0808_soup_servings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0808_SoupServings_Approach2}.
 * Problem: Soup Servings - https://leetcode.com/problems/soup-servings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0808_SoupServings_Approach2Test {

    private final Solution0808_SoupServings_Approach2 solution = new Solution0808_SoupServings_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 50
        // Output: 0.62500
        int n = 50;
        double expected = 0.625;

        double actual = solution.soupServings(n);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 100
        // Output: 0.71875
        int n = 100;
        double expected = 0.71875;

        double actual = solution.soupServings(n);

        assertEquals(expected, actual, 1e-5);
    }
}
