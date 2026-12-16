package leetcode.trees.lc_0096_unique_binary_search_trees.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0096_UniqueBinarySearchTrees}.
 * Problem: Unique Binary Search Trees - https://leetcode.com/problems/unique-binary-search-trees/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0096_UniqueBinarySearchTreesTest {

    private final Solution0096_UniqueBinarySearchTrees solution = new Solution0096_UniqueBinarySearchTrees();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: 5
        int n = 3;
        int expected = 5;

        int actual = solution.numTrees(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 1
        int n = 1;
        int expected = 1;

        int actual = solution.numTrees(n);

        assertEquals(expected, actual);
    }
}
