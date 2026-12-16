package leetcode.arrays.lc_1654_minimum_jumps_to_reach_home.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1654_MinimumJumpsToReachHome}.
 * Problem: Minimum Jumps to Reach Home - https://leetcode.com/problems/minimum-jumps-to-reach-home/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1654_MinimumJumpsToReachHomeTest {

    private final Solution1654_MinimumJumpsToReachHome solution = new Solution1654_MinimumJumpsToReachHome();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  forbidden = [14,4,18,1,15], a = 3, b = 15, x = 9
        // Output: 3
        int[] forbidden = new int[]{14, 4, 18, 1, 15};
        int a = 3;
        int b = 15;
        int x = 9;
        int expected = 3;

        int actual = solution.minimumJumps(forbidden, a, b, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  forbidden = [8,3,16,6,12,20], a = 15, b = 13, x = 11
        // Output: -1
        int[] forbidden = new int[]{8, 3, 16, 6, 12, 20};
        int a = 15;
        int b = 13;
        int x = 11;
        int expected = -1;

        int actual = solution.minimumJumps(forbidden, a, b, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  forbidden = [1,6,2,14,5,17,4], a = 16, b = 9, x = 7
        // Output: 2
        int[] forbidden = new int[]{1, 6, 2, 14, 5, 17, 4};
        int a = 16;
        int b = 9;
        int x = 7;
        int expected = 2;

        int actual = solution.minimumJumps(forbidden, a, b, x);

        assertEquals(expected, actual);
    }
}
