package leetcode.trees.lc_2096_step_by_step_directions_from_a_binary_tree_node_to_another.java;

// Problem: Step-By-Step Directions From a Binary Tree Node to Another
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/step-by-step-directions-from-a-binary-tree-node-to-another/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2096 - Step-By-Step Directions From a Binary Tree Node to Another (Medium)
 *
 * You are given the root of a binary tree with n nodes. Each node is uniquely assigned a value from 1 to n.
 * You are also given an integer startValue representing the value of the start node s, and a different
 * integer destValue representing the value of the destination node t.
 *
 * Find the shortest path starting from node s and ending at node t. Generate step-by-step directions of
 * such path as a string consisting of only the uppercase letters 'L', 'R', and 'U'. Each letter indicates a
 * specific direction:
 *
 * - 'L' means to go from a node to its left child node.
 *
 * - 'R' means to go from a node to its right child node.
 *
 * - 'U' means to go from a node to its parent node.
 *
 * Return the step-by-step directions of the shortest path from node s to node t.
 *
 * Example 1:
 *
 * Input: root = [5,1,2,3,null,6,4], startValue = 3, destValue = 6
 * Output: "UURL"
 * Explanation: The shortest path is: 3 -> 1 -> 5 -> 2 -> 6.
 *
 * Example 2:
 *
 * Input: root = [2,1], startValue = 2, destValue = 1
 * Output: "L"
 * Explanation: The shortest path is: 2 -> 1.
 *
 * Constraints:
 *
 * - The number of nodes in the tree is n.
 *
 * - 2 <= n <= 10^5
 *
 * - 1 <= Node.val <= n
 *
 * - All the values in the tree are unique.
 *
 * - 1 <= startValue, destValue <= n
 *
 * - startValue != destValue
 */
public class Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach3 {

    public String getDirections(TreeNode root, int startValue, int destValue) {
        StringBuilder startPath = new StringBuilder();
        StringBuilder destPath = new StringBuilder();

        // Find paths from root to start and destination nodes
        findPath(root, startValue, startPath);
        findPath(root, destValue, destPath);

        StringBuilder directions = new StringBuilder();
        int commonPathLength = 0;

        // Find the length of the common path
        while (
            commonPathLength < startPath.length() &&
            commonPathLength < destPath.length() &&
            startPath.charAt(commonPathLength) ==
            destPath.charAt(commonPathLength)
        ) {
            commonPathLength++;
        }

        // Add "U" for each step to go up from start to common ancestor
        for (int i = 0; i < startPath.length() - commonPathLength; i++) {
            directions.append("U");
        }

        // Add directions from common ancestor to destination
        for (int i = commonPathLength; i < destPath.length(); i++) {
            directions.append(destPath.charAt(i));
        }

        return directions.toString();
    }

    private boolean findPath(TreeNode node, int target, StringBuilder path) {
        if (node == null) {
            return false;
        }

        if (node.val == target) {
            return true;
        }

        // Try left subtree
        path.append("L");
        if (findPath(node.left, target, path)) {
            return true;
        }
        path.deleteCharAt(path.length() - 1); // Remove last character

        // Try right subtree
        path.append("R");
        if (findPath(node.right, target, path)) {
            return true;
        }
        path.deleteCharAt(path.length() - 1); // Remove last character

        return false;
    }
}
