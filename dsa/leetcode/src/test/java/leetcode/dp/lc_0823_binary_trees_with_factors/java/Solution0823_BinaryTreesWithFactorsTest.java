package leetcode.dp.lc_0823_binary_trees_with_factors.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0823_BinaryTreesWithFactors}.
 * Problem: Binary Trees With Factors - https://leetcode.com/problems/binary-trees-with-factors/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0823_BinaryTreesWithFactorsTest {

    private final Solution0823_BinaryTreesWithFactors solution = new Solution0823_BinaryTreesWithFactors();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [2,4]
        // Output: 3
        int[] arr = new int[]{2, 4};
        int expected = 3;

        int actual = solution.numFactoredBinaryTrees(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [2,4,5,10]
        // Output: 7
        int[] arr = new int[]{2, 4, 5, 10};
        int expected = 7;

        int actual = solution.numFactoredBinaryTrees(arr);

        assertEquals(expected, actual);
    }
}
