package leetcode.trees.lc_0114_flatten_binary_tree_to_linked_list.java;

// Problem: Flatten Binary Tree to Linked List
// Approach 1/2: 2-Approaches In place 🧠| Depth-First Search 🎯| Java, Javascript, Python, C++ 🔥
// Source: https://leetcode.com/problems/flatten-binary-tree-to-linked-list/

import java.util.*;

// ✅ Approach 1: Extra Space (Preorder Traversal)
/**
 * [PROBLEM STATEMENT]
 * #114 - Flatten Binary Tree to Linked List (Medium)
 *
 * Given the root of a binary tree, flatten the tree into a "linked list":
 *
 * - The "linked list" should use the same TreeNode class where the right child pointer points to the next
 * node in the list and the left child pointer is always null.
 *
 * - The "linked list" should be in the same order as a pre-order traversal of the binary tree.
 *
 * Example 1:
 *
 * Input: root = [1,2,5,3,4,null,6]
 * Output: [1,null,2,null,3,null,4,null,5,null,6]
 *
 * Example 2:
 *
 * Input: root = []
 * Output: []
 *
 * Example 3:
 *
 * Input: root = [0]
 * Output: [0]
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 2000].
 *
 * - -100 <= Node.val <= 100
 *
 * Follow up: Can you flatten the tree in-place (with O(1) extra space)?
 */
public class Solution0114_FlattenBinaryTreeToLinkedList_Approach1 {
    public void flatten(TreeNode root) {
        if (root == null) return;
        List<TreeNode> nodes = new ArrayList<>();
        preorder(root, nodes);

        for (int i = 0; i < nodes.size() - 1; i++) {
            nodes.get(i).left = null;
            nodes.get(i).right = nodes.get(i + 1);
        }
    }

    private void preorder(TreeNode node, List<TreeNode> nodes) {
        if (node == null) return;
        nodes.add(node);
        preorder(node.left, nodes);
        preorder(node.right, nodes);
    }
}

// ✅ Approach 2: In-Place Optimized
class Solution {
    public void flatten(TreeNode root) {
        TreeNode current = root;
        while (current != null) {
            if (current.left != null) {
                TreeNode temp = current.left;
                while (temp.right != null) {
                    temp = temp.right;
                }
                temp.right = current.right;
                current.right = current.left;
                current.left = null;
            }
            current = current.right;
        }
    }
}
