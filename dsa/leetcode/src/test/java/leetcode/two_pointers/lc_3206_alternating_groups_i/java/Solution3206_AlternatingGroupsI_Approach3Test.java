package leetcode.two_pointers.lc_3206_alternating_groups_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3206_AlternatingGroupsI_Approach3}.
 * Problem: Alternating Groups I - https://leetcode.com/problems/alternating-groups-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3206_AlternatingGroupsI_Approach3Test {

    private final Solution3206_AlternatingGroupsI_Approach3 solution = new Solution3206_AlternatingGroupsI_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  colors = [1,1,1]
        // Output: 0
        int[] colors = new int[]{1, 1, 1};
        int expected = 0;

        int actual = solution.numberOfAlternatingGroups(colors);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  colors = [0,1,0,0,1]
        // Output: 3
        int[] colors = new int[]{0, 1, 0, 0, 1};
        int expected = 3;

        int actual = solution.numberOfAlternatingGroups(colors);

        assertEquals(expected, actual);
    }
}
