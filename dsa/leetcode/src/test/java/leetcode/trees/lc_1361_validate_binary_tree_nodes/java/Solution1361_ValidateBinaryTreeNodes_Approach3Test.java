package leetcode.trees.lc_1361_validate_binary_tree_nodes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1361_ValidateBinaryTreeNodes_Approach3}.
 * Problem: Validate Binary Tree Nodes - https://leetcode.com/problems/validate-binary-tree-nodes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1361_ValidateBinaryTreeNodes_Approach3Test {

    private final Solution1361_ValidateBinaryTreeNodes_Approach3 solution = new Solution1361_ValidateBinaryTreeNodes_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, leftChild = [1,-1,3,-1], rightChild = [2,-1,-1,-1]
        // Output: true
        int n = 4;
        int[] leftChild = new int[]{1, -1, 3, -1};
        int[] rightChild = new int[]{2, -1, -1, -1};
        boolean expected = true;

        boolean actual = solution.validateBinaryTreeNodes(n, leftChild, rightChild);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, leftChild = [1,-1,3,-1], rightChild = [2,3,-1,-1]
        // Output: false
        int n = 4;
        int[] leftChild = new int[]{1, -1, 3, -1};
        int[] rightChild = new int[]{2, 3, -1, -1};
        boolean expected = false;

        boolean actual = solution.validateBinaryTreeNodes(n, leftChild, rightChild);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2, leftChild = [1,0], rightChild = [-1,-1]
        // Output: false
        int n = 2;
        int[] leftChild = new int[]{1, 0};
        int[] rightChild = new int[]{-1, -1};
        boolean expected = false;

        boolean actual = solution.validateBinaryTreeNodes(n, leftChild, rightChild);

        assertEquals(expected, actual);
    }
}
