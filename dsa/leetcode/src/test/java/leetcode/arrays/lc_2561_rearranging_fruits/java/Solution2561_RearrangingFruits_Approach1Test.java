package leetcode.arrays.lc_2561_rearranging_fruits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2561_RearrangingFruits_Approach1}.
 * Problem: Rearranging Fruits - https://leetcode.com/problems/rearranging-fruits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2561_RearrangingFruits_Approach1Test {

    private final Solution2561_RearrangingFruits_Approach1 solution = new Solution2561_RearrangingFruits_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  basket1 = [4,2,2,2], basket2 = [1,4,1,2]
        // Output: 1
        int[] basket1 = new int[]{4, 2, 2, 2};
        int[] basket2 = new int[]{1, 4, 1, 2};
        long expected = 1L;

        long actual = solution.minCost(basket1, basket2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  basket1 = [2,3,4,1], basket2 = [3,2,5,1]
        // Output: -1
        int[] basket1 = new int[]{2, 3, 4, 1};
        int[] basket2 = new int[]{3, 2, 5, 1};
        long expected = -1L;

        long actual = solution.minCost(basket1, basket2);

        assertEquals(expected, actual);
    }
}
