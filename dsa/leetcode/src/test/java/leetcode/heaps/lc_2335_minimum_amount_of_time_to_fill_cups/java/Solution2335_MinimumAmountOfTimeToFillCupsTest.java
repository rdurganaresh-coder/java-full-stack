package leetcode.heaps.lc_2335_minimum_amount_of_time_to_fill_cups.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2335_MinimumAmountOfTimeToFillCups}.
 * Problem: Minimum Amount of Time to Fill Cups - https://leetcode.com/problems/minimum-amount-of-time-to-fill-cups/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2335_MinimumAmountOfTimeToFillCupsTest {

    private final Solution2335_MinimumAmountOfTimeToFillCups solution = new Solution2335_MinimumAmountOfTimeToFillCups();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  amount = [1,4,2]
        // Output: 4
        int[] amount = new int[]{1, 4, 2};
        int expected = 4;

        int actual = solution.fillCups(amount);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  amount = [5,4,4]
        // Output: 7
        int[] amount = new int[]{5, 4, 4};
        int expected = 7;

        int actual = solution.fillCups(amount);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  amount = [5,0,0]
        // Output: 5
        int[] amount = new int[]{5, 0, 0};
        int expected = 5;

        int actual = solution.fillCups(amount);

        assertEquals(expected, actual);
    }
}
