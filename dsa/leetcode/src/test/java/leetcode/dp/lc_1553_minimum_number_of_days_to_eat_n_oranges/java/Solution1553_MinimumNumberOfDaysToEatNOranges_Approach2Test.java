package leetcode.dp.lc_1553_minimum_number_of_days_to_eat_n_oranges.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1553_MinimumNumberOfDaysToEatNOranges_Approach2}.
 * Problem: Minimum Number of Days to Eat N Oranges - https://leetcode.com/problems/minimum-number-of-days-to-eat-n-oranges/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1553_MinimumNumberOfDaysToEatNOranges_Approach2Test {

    private final Solution1553_MinimumNumberOfDaysToEatNOranges_Approach2 solution = new Solution1553_MinimumNumberOfDaysToEatNOranges_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10
        // Output: 4
        int n = 10;
        int expected = 4;

        int actual = solution.minDays(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6
        // Output: 3
        int n = 6;
        int expected = 3;

        int actual = solution.minDays(n);

        assertEquals(expected, actual);
    }
}
