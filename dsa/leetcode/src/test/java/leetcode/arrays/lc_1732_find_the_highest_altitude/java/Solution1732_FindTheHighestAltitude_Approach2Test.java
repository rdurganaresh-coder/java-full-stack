package leetcode.arrays.lc_1732_find_the_highest_altitude.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1732_FindTheHighestAltitude_Approach2}.
 * Problem: Find the Highest Altitude - https://leetcode.com/problems/find-the-highest-altitude/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1732_FindTheHighestAltitude_Approach2Test {

    private final Solution1732_FindTheHighestAltitude_Approach2 solution = new Solution1732_FindTheHighestAltitude_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  gain = [-5,1,5,0,-7]
        // Output: 1
        int[] gain = new int[]{-5, 1, 5, 0, -7};
        int expected = 1;

        int actual = solution.largestAltitude(gain);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  gain = [-4,-3,-2,-1,4,3,2]
        // Output: 0
        int[] gain = new int[]{-4, -3, -2, -1, 4, 3, 2};
        int expected = 0;

        int actual = solution.largestAltitude(gain);

        assertEquals(expected, actual);
    }
}
