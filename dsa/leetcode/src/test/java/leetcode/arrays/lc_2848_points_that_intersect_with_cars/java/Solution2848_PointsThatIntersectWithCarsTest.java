package leetcode.arrays.lc_2848_points_that_intersect_with_cars.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2848_PointsThatIntersectWithCars}.
 * Problem: Points That Intersect With Cars - https://leetcode.com/problems/points-that-intersect-with-cars/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2848_PointsThatIntersectWithCarsTest {

    private final Solution2848_PointsThatIntersectWithCars solution = new Solution2848_PointsThatIntersectWithCars();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [[3,6],[1,5],[4,7]]
        // Output: 7
        List<List<Integer>> nums = new ArrayList<>(List.of(List.of(3, 6), List.of(1, 5), List.of(4, 7)));
        int expected = 7;

        int actual = solution.numberOfPoints(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [[1,3],[5,8]]
        // Output: 7
        List<List<Integer>> nums = new ArrayList<>(List.of(List.of(1, 3), List.of(5, 8)));
        int expected = 7;

        int actual = solution.numberOfPoints(nums);

        assertEquals(expected, actual);
    }
}
