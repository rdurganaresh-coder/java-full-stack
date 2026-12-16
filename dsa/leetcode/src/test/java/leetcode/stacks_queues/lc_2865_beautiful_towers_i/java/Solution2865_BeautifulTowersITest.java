package leetcode.stacks_queues.lc_2865_beautiful_towers_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2865_BeautifulTowersI}.
 * Problem: Beautiful Towers I - https://leetcode.com/problems/beautiful-towers-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2865_BeautifulTowersITest {

    private final Solution2865_BeautifulTowersI solution = new Solution2865_BeautifulTowersI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  heights = [5,3,4,1,1]
        // Output: 13
        int[] heights = new int[]{5, 3, 4, 1, 1};
        long expected = 13L;

        long actual = solution.maximumSumOfHeights(heights);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  heights = [6,5,3,9,2,7]
        // Output: 22
        int[] heights = new int[]{6, 5, 3, 9, 2, 7};
        long expected = 22L;

        long actual = solution.maximumSumOfHeights(heights);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  heights = [3,2,5,5,2,3]
        // Output: 18
        int[] heights = new int[]{3, 2, 5, 5, 2, 3};
        long expected = 18L;

        long actual = solution.maximumSumOfHeights(heights);

        assertEquals(expected, actual);
    }
}
