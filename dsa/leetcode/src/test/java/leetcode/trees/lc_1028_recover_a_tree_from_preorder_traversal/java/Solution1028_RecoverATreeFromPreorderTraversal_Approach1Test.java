package leetcode.trees.lc_1028_recover_a_tree_from_preorder_traversal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1028_RecoverATreeFromPreorderTraversal_Approach1}.
 * Problem: Recover a Tree From Preorder Traversal - https://leetcode.com/problems/recover-a-tree-from-preorder-traversal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1028_RecoverATreeFromPreorderTraversal_Approach1Test {

    private final Solution1028_RecoverATreeFromPreorderTraversal_Approach1 solution = new Solution1028_RecoverATreeFromPreorderTraversal_Approach1();

    @Test
    @Disabled("Examples use custom types (ListNode/TreeNode/...) or a design-style API - write these cases by hand")
    void addMoreCases() {
        // Method under test: TreeNode recoverFromPreorder(String traversal)
        // Example 1: Input: traversal = "1-2--3--4-5--6--7" | Output: [1,2,5,3,4,6,7]
        // Example 2: Input: traversal = "1-2--3---4-5--6---7" | Output: [1,2,5,3,null,6,null,4,null,7]
        // Example 3: Input: traversal = "1-401--349---90--88" | Output: [1,401,null,349,88,90]
        // TODO: translate the example(s) above into assertions
    }
}
