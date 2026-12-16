package leetcode.heaps.lc_0502_ipo.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0502_Ipo}.
 * Problem: IPO - https://leetcode.com/problems/ipo/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0502_IpoTest {

    private final Solution0502_Ipo solution = new Solution0502_Ipo();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 2, w = 0, profits = [1,2,3], capital = [0,1,1]
        // Output: 4
        int k = 2;
        int w = 0;
        int[] profits = new int[]{1, 2, 3};
        int[] capital = new int[]{0, 1, 1};
        int expected = 4;

        int actual = solution.findMaximizedCapital(k, w, profits, capital);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 3, w = 0, profits = [1,2,3], capital = [0,1,2]
        // Output: 6
        int k = 3;
        int w = 0;
        int[] profits = new int[]{1, 2, 3};
        int[] capital = new int[]{0, 1, 2};
        int expected = 6;

        int actual = solution.findMaximizedCapital(k, w, profits, capital);

        assertEquals(expected, actual);
    }
}
