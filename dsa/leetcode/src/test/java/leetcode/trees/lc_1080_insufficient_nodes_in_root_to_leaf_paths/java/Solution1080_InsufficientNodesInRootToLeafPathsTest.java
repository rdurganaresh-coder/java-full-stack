package leetcode.trees.lc_1080_insufficient_nodes_in_root_to_leaf_paths.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1080_InsufficientNodesInRootToLeafPaths}.
 * Problem: Insufficient Nodes in Root to Leaf Paths - https://leetcode.com/problems/insufficient-nodes-in-root-to-leaf-paths/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1080_InsufficientNodesInRootToLeafPathsTest {

    private final Solution1080_InsufficientNodesInRootToLeafPaths solution = new Solution1080_InsufficientNodesInRootToLeafPaths();

    @Test
    @Disabled("Examples use custom types (ListNode/TreeNode/...) or a design-style API - write these cases by hand")
    void addMoreCases() {
        // Method under test: TreeNode sufficientSubset(TreeNode root, int limit)
        // Example 1: Input: root = [1,2,3,4,-99,-99,7,8,9,-99,-99,12,13,-99,14], limit = 1 | Output: [1,2,3,4,null,null,7,8,9,null,14]
        // Example 2: Input: root = [5,4,8,11,null,17,4,7,1,null,null,5,3], limit = 22 | Output: [5,4,8,11,null,17,4,7,null,null,null,5]
        // Example 3: Input: root = [1,2,-3,-5,null,4,null], limit = -1 | Output: [1,null,-3,4]
        // TODO: translate the example(s) above into assertions
    }
}
