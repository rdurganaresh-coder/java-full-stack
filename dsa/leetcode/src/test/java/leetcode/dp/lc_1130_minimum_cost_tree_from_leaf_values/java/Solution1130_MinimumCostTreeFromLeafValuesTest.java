package leetcode.dp.lc_1130_minimum_cost_tree_from_leaf_values.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1130_MinimumCostTreeFromLeafValues}.
 * Problem: Minimum Cost Tree From Leaf Values - https://leetcode.com/problems/minimum-cost-tree-from-leaf-values/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1130_MinimumCostTreeFromLeafValuesTest {

    private final Solution1130_MinimumCostTreeFromLeafValues solution = new Solution1130_MinimumCostTreeFromLeafValues();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [6,2,4]
        // Output: 32
        int[] arr = new int[]{6, 2, 4};
        int expected = 32;

        int actual = solution.mctFromLeafValues(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [4,11]
        // Output: 44
        int[] arr = new int[]{4, 11};
        int expected = 44;

        int actual = solution.mctFromLeafValues(arr);

        assertEquals(expected, actual);
    }
}
