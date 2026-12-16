package leetcode.arrays.lc_0849_maximize_distance_to_closest_person.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0849_MaximizeDistanceToClosestPerson_Approach3}.
 * Problem: Maximize Distance to Closest Person - https://leetcode.com/problems/maximize-distance-to-closest-person/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0849_MaximizeDistanceToClosestPerson_Approach3Test {

    private final Solution0849_MaximizeDistanceToClosestPerson_Approach3 solution = new Solution0849_MaximizeDistanceToClosestPerson_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  seats = [1,0,0,0,1,0,1]
        // Output: 2
        int[] seats = new int[]{1, 0, 0, 0, 1, 0, 1};
        int expected = 2;

        int actual = solution.maxDistToClosest(seats);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  seats = [1,0,0,0]
        // Output: 3
        int[] seats = new int[]{1, 0, 0, 0};
        int expected = 3;

        int actual = solution.maxDistToClosest(seats);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  seats = [0,1]
        // Output: 1
        int[] seats = new int[]{0, 1};
        int expected = 1;

        int actual = solution.maxDistToClosest(seats);

        assertEquals(expected, actual);
    }
}
