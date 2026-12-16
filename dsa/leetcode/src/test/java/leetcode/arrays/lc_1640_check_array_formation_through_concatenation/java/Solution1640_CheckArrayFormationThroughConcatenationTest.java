package leetcode.arrays.lc_1640_check_array_formation_through_concatenation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1640_CheckArrayFormationThroughConcatenation}.
 * Problem: Check Array Formation Through Concatenation - https://leetcode.com/problems/check-array-formation-through-concatenation/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1640_CheckArrayFormationThroughConcatenationTest {

    private final Solution1640_CheckArrayFormationThroughConcatenation solution = new Solution1640_CheckArrayFormationThroughConcatenation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [15,88], pieces = [[88],[15]]
        // Output: true
        int[] arr = new int[]{15, 88};
        int[][] pieces = new int[][]{{88}, {15}};
        boolean expected = true;

        boolean actual = solution.canFormArray(arr, pieces);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [49,18,16], pieces = [[16,18,49]]
        // Output: false
        int[] arr = new int[]{49, 18, 16};
        int[][] pieces = new int[][]{{16, 18, 49}};
        boolean expected = false;

        boolean actual = solution.canFormArray(arr, pieces);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [91,4,64,78], pieces = [[78],[4,64],[91]]
        // Output: true
        int[] arr = new int[]{91, 4, 64, 78};
        int[][] pieces = new int[][]{{78}, {4, 64}, {91}};
        boolean expected = true;

        boolean actual = solution.canFormArray(arr, pieces);

        assertEquals(expected, actual);
    }
}
