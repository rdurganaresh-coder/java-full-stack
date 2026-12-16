package leetcode.dp.lc_3376_minimum_time_to_break_locks_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3376_MinimumTimeToBreakLocksI}.
 * Problem: Minimum Time to Break Locks I - https://leetcode.com/problems/minimum-time-to-break-locks-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3376_MinimumTimeToBreakLocksITest {

    private final Solution3376_MinimumTimeToBreakLocksI solution = new Solution3376_MinimumTimeToBreakLocksI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  strength = [3,4,1], k = 1
        // Output: 4
        List<Integer> strength = new ArrayList<>(List.of(3, 4, 1));
        int k = 1;
        int expected = 4;

        int actual = solution.findMinimumTime(strength, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  strength = [2,5,4], k = 2
        // Output: 5
        List<Integer> strength = new ArrayList<>(List.of(2, 5, 4));
        int k = 2;
        int expected = 5;

        int actual = solution.findMinimumTime(strength, k);

        assertEquals(expected, actual);
    }
}
