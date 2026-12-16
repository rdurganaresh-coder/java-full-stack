package leetcode.trees.lc_2641_cousins_in_binary_tree_ii.java;

// Problem: Cousins in Binary Tree II
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/cousins-in-binary-tree-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2641 - Cousins in Binary Tree II (Medium)
 *
 * Given the root of a binary tree, replace the value of each node in the tree with the sum of all its
 * cousins' values.
 *
 * Two nodes of a binary tree are cousins if they have the same depth with different parents.
 *
 * Return the root of the modified tree.
 *
 * Note that the depth of a node is the number of edges in the path from the root node to it.
 *
 * Example 1:
 *
 * Input: root = [5,4,9,1,10,null,7]
 * Output: [0,0,0,7,7,null,11]
 * Explanation: The diagram above shows the initial binary tree and the binary tree after changing the value
 * of each node.
 * - Node with value 5 does not have any cousins so its sum is 0.
 * - Node with value 4 does not have any cousins so its sum is 0.
 * - Node with value 9 does not have any cousins so its sum is 0.
 * - Node with value 1 has a cousin with value 7 so its sum is 7.
 * - Node with value 10 has a cousin with value 7 so its sum is 7.
 * - Node with value 7 has cousins with values 1 and 10 so its sum is 11.
 *
 * Example 2:
 *
 * Input: root = [3,1,2]
 * Output: [0,0,0]
 * Explanation: The diagram above shows the initial binary tree and the binary tree after changing the value
 * of each node.
 * - Node with value 3 does not have any cousins so its sum is 0.
 * - Node with value 1 does not have any cousins so its sum is 0.
 * - Node with value 2 does not have any cousins so its sum is 0.
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 10^5].
 *
 * - 1 <= Node.val <= 10^4
 */
public class Solution2641_CousinsInBinaryTreeIi_Approach3 {

    public TreeNode replaceValueInTree(TreeNode root) {
        if (root == null) {
            return root;
        }

        Queue<TreeNode> nodeQueue = new LinkedList<>();
        nodeQueue.offer(root);
        int currentLevelSum = root.val;

        while (!nodeQueue.isEmpty()) {
            int levelSize = nodeQueue.size();
            int nextLevelSum = 0;

            for (int i = 0; i < levelSize; i++) {
                TreeNode currentNode = nodeQueue.poll();
                // Update node value to cousin sum
                currentNode.val = currentLevelSum - currentNode.val;

                // Calculate sibling sum
                int siblingSum =
                    (currentNode.left != null ? currentNode.left.val : 0) +
                    (currentNode.right != null ? currentNode.right.val : 0);

                if (currentNode.left != null) {
                    nextLevelSum += currentNode.left.val; // Accumulate next level sum
                    currentNode.left.val = siblingSum; // Update left child's value
                    nodeQueue.offer(currentNode.left); // Add to queue for next level
                }
                if (currentNode.right != null) {
                    nextLevelSum += currentNode.right.val; // Accumulate next level sum
                    currentNode.right.val = siblingSum; // Update right child's value
                    nodeQueue.offer(currentNode.right); // Add to queue for next level
                }
            }

            currentLevelSum = nextLevelSum; // Update current level sum for next iteration
        }
        return root;
    }
}
