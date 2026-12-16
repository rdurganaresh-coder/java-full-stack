package leetcode.dp.lc_1387_sort_integers_by_the_power_value.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1387_SortIntegersByThePowerValue}.
 * Problem: Sort Integers by The Power Value - https://leetcode.com/problems/sort-integers-by-the-power-value/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1387_SortIntegersByThePowerValueTest {

    private final Solution1387_SortIntegersByThePowerValue solution = new Solution1387_SortIntegersByThePowerValue();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  lo = 12, hi = 15, k = 2
        // Output: 13
        int lo = 12;
        int hi = 15;
        int k = 2;
        int expected = 13;

        int actual = solution.getKth(lo, hi, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  lo = 7, hi = 11, k = 4
        // Output: 7
        int lo = 7;
        int hi = 11;
        int k = 4;
        int expected = 7;

        int actual = solution.getKth(lo, hi, k);

        assertEquals(expected, actual);
    }
}
