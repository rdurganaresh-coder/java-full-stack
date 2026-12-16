package leetcode.math_bits.lc_2240_number_of_ways_to_buy_pens_and_pencils.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2240_NumberOfWaysToBuyPensAndPencils}.
 * Problem: Number of Ways to Buy Pens and Pencils - https://leetcode.com/problems/number-of-ways-to-buy-pens-and-pencils/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2240_NumberOfWaysToBuyPensAndPencilsTest {

    private final Solution2240_NumberOfWaysToBuyPensAndPencils solution = new Solution2240_NumberOfWaysToBuyPensAndPencils();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  total = 20, cost1 = 10, cost2 = 5
        // Output: 9
        int total = 20;
        int cost1 = 10;
        int cost2 = 5;
        long expected = 9L;

        long actual = solution.waysToBuyPensPencils(total, cost1, cost2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  total = 5, cost1 = 10, cost2 = 10
        // Output: 1
        int total = 5;
        int cost1 = 10;
        int cost2 = 10;
        long expected = 1L;

        long actual = solution.waysToBuyPensPencils(total, cost1, cost2);

        assertEquals(expected, actual);
    }
}
