package leetcode.dp.lc_2147_number_of_ways_to_divide_a_long_corridor.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2147_NumberOfWaysToDivideALongCorridor_Approach1}.
 * Problem: Number of Ways to Divide a Long Corridor - https://leetcode.com/problems/number-of-ways-to-divide-a-long-corridor/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2147_NumberOfWaysToDivideALongCorridor_Approach1Test {

    private final Solution2147_NumberOfWaysToDivideALongCorridor_Approach1 solution = new Solution2147_NumberOfWaysToDivideALongCorridor_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  corridor = "SSPPSPS"
        // Output: 3
        String corridor = "SSPPSPS";
        int expected = 3;

        int actual = solution.numberOfWays(corridor);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  corridor = "PPSPSP"
        // Output: 1
        String corridor = "PPSPSP";
        int expected = 1;

        int actual = solution.numberOfWays(corridor);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  corridor = "S"
        // Output: 0
        String corridor = "S";
        int expected = 0;

        int actual = solution.numberOfWays(corridor);

        assertEquals(expected, actual);
    }
}
