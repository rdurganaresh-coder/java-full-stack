package leetcode.arrays.lc_0624_maximum_distance_in_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0624_MaximumDistanceInArrays}.
 * Problem: Maximum Distance in Arrays - https://leetcode.com/problems/maximum-distance-in-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0624_MaximumDistanceInArraysTest {

    private final Solution0624_MaximumDistanceInArrays solution = new Solution0624_MaximumDistanceInArrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arrays = [[1,2,3],[4,5],[1,2,3]]
        // Output: 4
        List<List<Integer>> arrays = new ArrayList<>(List.of(List.of(1, 2, 3), List.of(4, 5), List.of(1, 2, 3)));
        int expected = 4;

        int actual = solution.maxDistance(arrays);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arrays = [[1],[1]]
        // Output: 0
        List<List<Integer>> arrays = new ArrayList<>(List.of(List.of(1), List.of(1)));
        int expected = 0;

        int actual = solution.maxDistance(arrays);

        assertEquals(expected, actual);
    }
}
