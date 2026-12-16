package leetcode.trees.lc_2196_create_binary_tree_from_descriptions.java;

// Problem: Create Binary Tree From Descriptions
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/create-binary-tree-from-descriptions/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2196 - Create Binary Tree From Descriptions (Medium)
 *
 * You are given a 2D integer array descriptions where descriptions[i] = [parent_i, child_i, isLeft_i]
 * indicates that parent_i is the parent of child_i in a binary tree of unique values. Furthermore,
 *
 * - If isLeft_i == 1, then child_i is the left child of parent_i.
 *
 * - If isLeft_i == 0, then child_i is the right child of parent_i.
 *
 * Construct the binary tree described by descriptions and return its root.
 *
 * The test cases will be generated such that the binary tree is valid.
 *
 * Example 1:
 *
 * Input: descriptions = [[20,15,1],[20,17,0],[50,20,1],[50,80,0],[80,19,1]]
 * Output: [50,20,80,15,17,19]
 * Explanation: The root node is the node with value 50 since it has no parent.
 * The resulting binary tree is shown in the diagram.
 *
 * Example 2:
 *
 * Input: descriptions = [[1,2,1],[2,3,0],[3,4,1]]
 * Output: [1,2,null,null,3,4]
 * Explanation: The root node is the node with value 1 since it has no parent.
 * The resulting binary tree is shown in the diagram.
 *
 * Constraints:
 *
 * - 1 <= descriptions.length <= 10^4
 *
 * - descriptions[i].length == 3
 *
 * - 1 <= parent_i, child_i <= 10^5
 *
 * - 0 <= isLeft_i <= 1
 *
 * - The binary tree described by descriptions is valid.
 */
public class Solution2196_CreateBinaryTreeFromDescriptions_Approach3 {

    public TreeNode createBinaryTree(int[][] descriptions) {
        // Maps values to TreeNode pointers
        Map<Integer, TreeNode> nodeMap = new HashMap<>();

        // Stores values which are children in the descriptions
        Set<Integer> children = new HashSet<>();

        // Iterate through descriptions to create nodes and set up tree structure
        for (int[] description : descriptions) {
            // Extract parent value, child value, and whether it is a
            // left child (1) or right child (0)
            int parentValue = description[0];
            int childValue = description[1];
            boolean isLeft = description[2] == 1;

            // Create parent and child nodes if not already created
            if (!nodeMap.containsKey(parentValue)) {
                nodeMap.put(parentValue, new TreeNode(parentValue));
            }
            if (!nodeMap.containsKey(childValue)) {
                nodeMap.put(childValue, new TreeNode(childValue));
            }

            // Attach child node to parent's left or right branch
            if (isLeft) {
                nodeMap.get(parentValue).left = nodeMap.get(childValue);
            } else {
                nodeMap.get(parentValue).right = nodeMap.get(childValue);
            }

            // Mark child as a child in the set
            children.add(childValue);
        }

        // Find and return the root node
        for (TreeNode node : nodeMap.values()) {
            if (!children.contains(node.val)) {
                return node; // Root node found
            }
        }

        return null; // Should not occur according to problem statement
    }
}
