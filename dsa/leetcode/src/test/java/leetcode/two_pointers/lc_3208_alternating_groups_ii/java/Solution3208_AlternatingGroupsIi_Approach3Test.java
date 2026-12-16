package leetcode.two_pointers.lc_3208_alternating_groups_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3208_AlternatingGroupsIi_Approach3}.
 * Problem: Alternating Groups II - https://leetcode.com/problems/alternating-groups-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3208_AlternatingGroupsIi_Approach3Test {

    private final Solution3208_AlternatingGroupsIi_Approach3 solution = new Solution3208_AlternatingGroupsIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  colors = [0,1,0,1,0], k = 3
        // Output: 3
        int[] colors = new int[]{0, 1, 0, 1, 0};
        int k = 3;
        int expected = 3;

        int actual = solution.numberOfAlternatingGroups(colors, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  colors = [0,1,0,0,1,0,1], k = 6
        // Output: 2
        int[] colors = new int[]{0, 1, 0, 0, 1, 0, 1};
        int k = 6;
        int expected = 2;

        int actual = solution.numberOfAlternatingGroups(colors, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  colors = [1,1,0,1], k = 4
        // Output: 0
        int[] colors = new int[]{1, 1, 0, 1};
        int k = 4;
        int expected = 0;

        int actual = solution.numberOfAlternatingGroups(colors, k);

        assertEquals(expected, actual);
    }
}
