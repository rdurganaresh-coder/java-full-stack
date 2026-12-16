package leetcode.trees.lc_1104_path_in_zigzag_labelled_binary_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1104_PathInZigzagLabelledBinaryTree}.
 * Problem: Path In Zigzag Labelled Binary Tree - https://leetcode.com/problems/path-in-zigzag-labelled-binary-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1104_PathInZigzagLabelledBinaryTreeTest {

    private final Solution1104_PathInZigzagLabelledBinaryTree solution = new Solution1104_PathInZigzagLabelledBinaryTree();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  label = 14
        // Output: [1,3,4,14]
        int label = 14;
        List<Integer> expected = List.of(1, 3, 4, 14);

        List<Integer> actual = solution.pathInZigZagTree(label);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  label = 26
        // Output: [1,2,6,10,26]
        int label = 26;
        List<Integer> expected = List.of(1, 2, 6, 10, 26);

        List<Integer> actual = solution.pathInZigZagTree(label);

        assertEquals(expected, actual);
    }
}
