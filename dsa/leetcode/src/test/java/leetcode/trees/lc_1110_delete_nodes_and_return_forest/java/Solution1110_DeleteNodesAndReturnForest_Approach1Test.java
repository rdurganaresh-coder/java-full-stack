package leetcode.trees.lc_1110_delete_nodes_and_return_forest.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1110_DeleteNodesAndReturnForest_Approach1}.
 * Problem: Delete Nodes And Return Forest - https://leetcode.com/problems/delete-nodes-and-return-forest/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1110_DeleteNodesAndReturnForest_Approach1Test {

    private final Solution1110_DeleteNodesAndReturnForest_Approach1 solution = new Solution1110_DeleteNodesAndReturnForest_Approach1();

    @Test
    @Disabled("Examples use custom types (ListNode/TreeNode/...) or a design-style API - write these cases by hand")
    void addMoreCases() {
        // Method under test: List<TreeNode> delNodes(TreeNode root, int[] to_delete)
        // Example 1: Input: root = [1,2,3,4,5,6,7], to_delete = [3,5] | Output: [[1,2,null,4],[6],[7]]
        // Example 2: Input: root = [1,2,4,null,3], to_delete = [3] | Output: [[1,2,4]]
        // TODO: translate the example(s) above into assertions
    }
}
