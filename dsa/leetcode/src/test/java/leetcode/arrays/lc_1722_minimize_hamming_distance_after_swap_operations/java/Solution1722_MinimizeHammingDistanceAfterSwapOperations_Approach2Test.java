package leetcode.arrays.lc_1722_minimize_hamming_distance_after_swap_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach2}.
 * Problem: Minimize Hamming Distance After Swap Operations - https://leetcode.com/problems/minimize-hamming-distance-after-swap-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach2Test {

    private final Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach2 solution = new Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  source = [1,2,3,4], target = [2,1,4,5], allowedSwaps = [[0,1],[2,3]]
        // Output: 1
        int[] source = new int[]{1, 2, 3, 4};
        int[] target = new int[]{2, 1, 4, 5};
        int[][] allowedSwaps = new int[][]{{0, 1}, {2, 3}};
        int expected = 1;

        int actual = solution.minimumHammingDistance(source, target, allowedSwaps);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  source = [1,2,3,4], target = [1,3,2,4], allowedSwaps = []
        // Output: 2
        int[] source = new int[]{1, 2, 3, 4};
        int[] target = new int[]{1, 3, 2, 4};
        int[][] allowedSwaps = new int[][]{};
        int expected = 2;

        int actual = solution.minimumHammingDistance(source, target, allowedSwaps);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  source = [5,1,2,4,3], target = [1,5,4,2,3], allowedSwaps = [[0,4],[4,2],[1,3],[1,4]]
        // Output: 0
        int[] source = new int[]{5, 1, 2, 4, 3};
        int[] target = new int[]{1, 5, 4, 2, 3};
        int[][] allowedSwaps = new int[][]{{0, 4}, {4, 2}, {1, 3}, {1, 4}};
        int expected = 0;

        int actual = solution.minimumHammingDistance(source, target, allowedSwaps);

        assertEquals(expected, actual);
    }
}
