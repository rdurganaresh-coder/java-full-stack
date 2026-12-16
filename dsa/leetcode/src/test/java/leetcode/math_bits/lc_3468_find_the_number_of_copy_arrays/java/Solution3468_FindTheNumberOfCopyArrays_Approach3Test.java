package leetcode.math_bits.lc_3468_find_the_number_of_copy_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3468_FindTheNumberOfCopyArrays_Approach3}.
 * Problem: Find the Number of Copy Arrays - https://leetcode.com/problems/find-the-number-of-copy-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3468_FindTheNumberOfCopyArrays_Approach3Test {

    private final Solution3468_FindTheNumberOfCopyArrays_Approach3 solution = new Solution3468_FindTheNumberOfCopyArrays_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  original = [1,2,3,4], bounds = [[1,2],[2,3],[3,4],[4,5]]
        // Output: 2
        int[] original = new int[]{1, 2, 3, 4};
        int[][] bounds = new int[][]{{1, 2}, {2, 3}, {3, 4}, {4, 5}};
        int expected = 2;

        int actual = solution.countArrays(original, bounds);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  original = [1,2,3,4], bounds = [[1,10],[2,9],[3,8],[4,7]]
        // Output: 4
        int[] original = new int[]{1, 2, 3, 4};
        int[][] bounds = new int[][]{{1, 10}, {2, 9}, {3, 8}, {4, 7}};
        int expected = 4;

        int actual = solution.countArrays(original, bounds);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  original = [1,2,1,2], bounds = [[1,1],[2,3],[3,3],[2,3]]
        // Output: 0
        int[] original = new int[]{1, 2, 1, 2};
        int[][] bounds = new int[][]{{1, 1}, {2, 3}, {3, 3}, {2, 3}};
        int expected = 0;

        int actual = solution.countArrays(original, bounds);

        assertEquals(expected, actual);
    }
}
