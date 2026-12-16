package leetcode.dp.lc_0887_super_egg_drop.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0887_SuperEggDrop_Approach2}.
 * Problem: Super Egg Drop - https://leetcode.com/problems/super-egg-drop/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0887_SuperEggDrop_Approach2Test {

    private final Solution0887_SuperEggDrop_Approach2 solution = new Solution0887_SuperEggDrop_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 1, n = 2
        // Output: 2
        int k = 1;
        int n = 2;
        int expected = 2;

        int actual = solution.superEggDrop(k, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 2, n = 6
        // Output: 3
        int k = 2;
        int n = 6;
        int expected = 3;

        int actual = solution.superEggDrop(k, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  k = 3, n = 14
        // Output: 4
        int k = 3;
        int n = 14;
        int expected = 4;

        int actual = solution.superEggDrop(k, n);

        assertEquals(expected, actual);
    }
}
