package leetcode.heaps.lc_1488_avoid_flood_in_the_city.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1488_AvoidFloodInTheCity_Approach3}.
 * Problem: Avoid Flood in The City - https://leetcode.com/problems/avoid-flood-in-the-city/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1488_AvoidFloodInTheCity_Approach3Test {

    private final Solution1488_AvoidFloodInTheCity_Approach3 solution = new Solution1488_AvoidFloodInTheCity_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rains = [1,2,3,4]
        // Output: [-1,-1,-1,-1]
        int[] rains = new int[]{1, 2, 3, 4};
        int[] expected = new int[]{-1, -1, -1, -1};

        int[] actual = solution.avoidFlood(rains);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rains = [1,2,0,0,2,1]
        // Output: [-1,-1,2,1,-1,-1]
        int[] rains = new int[]{1, 2, 0, 0, 2, 1};
        int[] expected = new int[]{-1, -1, 2, 1, -1, -1};

        int[] actual = solution.avoidFlood(rains);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  rains = [1,2,0,1,2]
        // Output: []
        int[] rains = new int[]{1, 2, 0, 1, 2};
        int[] expected = new int[]{};

        int[] actual = solution.avoidFlood(rains);

        assertArrayEquals(expected, actual);
    }
}
