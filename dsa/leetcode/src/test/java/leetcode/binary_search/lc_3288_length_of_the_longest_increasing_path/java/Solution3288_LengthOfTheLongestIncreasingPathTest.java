package leetcode.binary_search.lc_3288_length_of_the_longest_increasing_path.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3288_LengthOfTheLongestIncreasingPath}.
 * Problem: Length of the Longest Increasing Path - https://leetcode.com/problems/length-of-the-longest-increasing-path/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3288_LengthOfTheLongestIncreasingPathTest {

    private final Solution3288_LengthOfTheLongestIncreasingPath solution = new Solution3288_LengthOfTheLongestIncreasingPath();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  coordinates = [[3,1],[2,2],[4,1],[0,0],[5,3]], k = 1
        // Output: 3
        int[][] coordinates = new int[][]{{3, 1}, {2, 2}, {4, 1}, {0, 0}, {5, 3}};
        int k = 1;
        int expected = 3;

        int actual = solution.maxPathLength(coordinates, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  coordinates = [[2,1],[7,0],[5,6]], k = 2
        // Output: 2
        int[][] coordinates = new int[][]{{2, 1}, {7, 0}, {5, 6}};
        int k = 2;
        int expected = 2;

        int actual = solution.maxPathLength(coordinates, k);

        assertEquals(expected, actual);
    }
}
