package leetcode.binary_search.lc_1954_minimum_garden_perimeter_to_collect_enough_apples.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1954_MinimumGardenPerimeterToCollectEnoughApples}.
 * Problem: Minimum Garden Perimeter to Collect Enough Apples - https://leetcode.com/problems/minimum-garden-perimeter-to-collect-enough-apples/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1954_MinimumGardenPerimeterToCollectEnoughApplesTest {

    private final Solution1954_MinimumGardenPerimeterToCollectEnoughApples solution = new Solution1954_MinimumGardenPerimeterToCollectEnoughApples();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  neededApples = 1
        // Output: 8
        long neededApples = 1L;
        long expected = 8L;

        long actual = solution.minimumPerimeter(neededApples);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  neededApples = 13
        // Output: 16
        long neededApples = 13L;
        long expected = 16L;

        long actual = solution.minimumPerimeter(neededApples);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  neededApples = 1000000000
        // Output: 5040
        long neededApples = 1000000000L;
        long expected = 5040L;

        long actual = solution.minimumPerimeter(neededApples);

        assertEquals(expected, actual);
    }
}
