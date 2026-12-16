package leetcode.trees.lc_2673_make_costs_of_paths_equal_in_a_binary_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2673_MakeCostsOfPathsEqualInABinaryTree}.
 * Problem: Make Costs of Paths Equal in a Binary Tree - https://leetcode.com/problems/make-costs-of-paths-equal-in-a-binary-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2673_MakeCostsOfPathsEqualInABinaryTreeTest {

    private final Solution2673_MakeCostsOfPathsEqualInABinaryTree solution = new Solution2673_MakeCostsOfPathsEqualInABinaryTree();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 7, cost = [1,5,2,2,3,3,1]
        // Output: 6
        int n = 7;
        int[] cost = new int[]{1, 5, 2, 2, 3, 3, 1};
        int expected = 6;

        int actual = solution.minIncrements(n, cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, cost = [5,3,3]
        // Output: 0
        int n = 3;
        int[] cost = new int[]{5, 3, 3};
        int expected = 0;

        int actual = solution.minIncrements(n, cost);

        assertEquals(expected, actual);
    }
}
