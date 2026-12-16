package leetcode.arrays.lc_2672_number_of_adjacent_elements_with_the_same_color.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2672_NumberOfAdjacentElementsWithTheSameColor}.
 * Problem: Number of Adjacent Elements With the Same Color - https://leetcode.com/problems/number-of-adjacent-elements-with-the-same-color/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2672_NumberOfAdjacentElementsWithTheSameColorTest {

    private final Solution2672_NumberOfAdjacentElementsWithTheSameColor solution = new Solution2672_NumberOfAdjacentElementsWithTheSameColor();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, queries = [[0,2],[1,2],[3,1],[1,1],[2,1]]
        // Output: [0,1,1,0,2]
        int n = 4;
        int[][] queries = new int[][]{{0, 2}, {1, 2}, {3, 1}, {1, 1}, {2, 1}};
        int[] expected = new int[]{0, 1, 1, 0, 2};

        int[] actual = solution.colorTheArray(n, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1, queries = [[0,100000]]
        // Output: [0]
        int n = 1;
        int[][] queries = new int[][]{{0, 100000}};
        int[] expected = new int[]{0};

        int[] actual = solution.colorTheArray(n, queries);

        assertArrayEquals(expected, actual);
    }
}
