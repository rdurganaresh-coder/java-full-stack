package leetcode.trees.lc_0331_verify_preorder_serialization_of_a_binary_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0331_VerifyPreorderSerializationOfABinaryTree}.
 * Problem: Verify Preorder Serialization of a Binary Tree - https://leetcode.com/problems/verify-preorder-serialization-of-a-binary-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0331_VerifyPreorderSerializationOfABinaryTreeTest {

    private final Solution0331_VerifyPreorderSerializationOfABinaryTree solution = new Solution0331_VerifyPreorderSerializationOfABinaryTree();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  preorder = "9,3,4,#,#,1,#,#,2,#,6,#,#"
        // Output: true
        String preorder = "9,3,4,#,#,1,#,#,2,#,6,#,#";
        boolean expected = true;

        boolean actual = solution.isValidSerialization(preorder);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  preorder = "1,#"
        // Output: false
        String preorder = "1,#";
        boolean expected = false;

        boolean actual = solution.isValidSerialization(preorder);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  preorder = "9,#,#,1"
        // Output: false
        String preorder = "9,#,#,1";
        boolean expected = false;

        boolean actual = solution.isValidSerialization(preorder);

        assertEquals(expected, actual);
    }
}
