package leetcode.dp.lc_3317_find_the_number_of_possible_ways_for_an_event.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3317_FindTheNumberOfPossibleWaysForAnEvent}.
 * Problem: Find the Number of Possible Ways for an Event - https://leetcode.com/problems/find-the-number-of-possible-ways-for-an-event/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3317_FindTheNumberOfPossibleWaysForAnEventTest {

    private final Solution3317_FindTheNumberOfPossibleWaysForAnEvent solution = new Solution3317_FindTheNumberOfPossibleWaysForAnEvent();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1, x = 2, y = 3
        // Output: 6
        int n = 1;
        int x = 2;
        int y = 3;
        int expected = 6;

        int actual = solution.numberOfWays(n, x, y);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, x = 2, y = 1
        // Output: 32
        int n = 5;
        int x = 2;
        int y = 1;
        int expected = 32;

        int actual = solution.numberOfWays(n, x, y);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, x = 3, y = 4
        // Output: 684
        int n = 3;
        int x = 3;
        int y = 4;
        int expected = 684;

        int actual = solution.numberOfWays(n, x, y);

        assertEquals(expected, actual);
    }
}
