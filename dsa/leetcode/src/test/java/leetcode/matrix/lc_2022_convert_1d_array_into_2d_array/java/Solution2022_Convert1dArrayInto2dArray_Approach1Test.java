package leetcode.matrix.lc_2022_convert_1d_array_into_2d_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2022_Convert1dArrayInto2dArray_Approach1}.
 * Problem: Convert 1D Array Into 2D Array - https://leetcode.com/problems/convert-1d-array-into-2d-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2022_Convert1dArrayInto2dArray_Approach1Test {

    private final Solution2022_Convert1dArrayInto2dArray_Approach1 solution = new Solution2022_Convert1dArrayInto2dArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  original = [1,2,3,4], m = 2, n = 2
        // Output: [[1,2],[3,4]]
        int[] original = new int[]{1, 2, 3, 4};
        int m = 2;
        int n = 2;
        int[][] expected = new int[][]{{1, 2}, {3, 4}};

        int[][] actual = solution.construct2DArray(original, m, n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  original = [1,2,3], m = 1, n = 3
        // Output: [[1,2,3]]
        int[] original = new int[]{1, 2, 3};
        int m = 1;
        int n = 3;
        int[][] expected = new int[][]{{1, 2, 3}};

        int[][] actual = solution.construct2DArray(original, m, n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  original = [1,2], m = 1, n = 1
        // Output: []
        int[] original = new int[]{1, 2};
        int m = 1;
        int n = 1;
        int[][] expected = new int[][]{};

        int[][] actual = solution.construct2DArray(original, m, n);

        assertArrayEquals(expected, actual);
    }
}
