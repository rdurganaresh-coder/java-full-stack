package leetcode.arrays.lc_2248_intersection_of_multiple_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2248_IntersectionOfMultipleArrays}.
 * Problem: Intersection of Multiple Arrays - https://leetcode.com/problems/intersection-of-multiple-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2248_IntersectionOfMultipleArraysTest {

    private final Solution2248_IntersectionOfMultipleArrays solution = new Solution2248_IntersectionOfMultipleArrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [[3,1,2,4,5],[1,2,3,4],[3,4,5,6]]
        // Output: [3,4]
        int[][] nums = new int[][]{{3, 1, 2, 4, 5}, {1, 2, 3, 4}, {3, 4, 5, 6}};
        List<Integer> expected = List.of(3, 4);

        List<Integer> actual = solution.intersection(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [[1,2,3],[4,5,6]]
        // Output: []
        int[][] nums = new int[][]{{1, 2, 3}, {4, 5, 6}};
        List<Integer> expected = List.of();

        List<Integer> actual = solution.intersection(nums);

        assertEquals(expected, actual);
    }
}
