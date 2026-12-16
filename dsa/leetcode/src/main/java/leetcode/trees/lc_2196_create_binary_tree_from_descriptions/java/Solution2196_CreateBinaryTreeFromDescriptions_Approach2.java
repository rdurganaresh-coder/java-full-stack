package leetcode.trees.lc_2196_create_binary_tree_from_descriptions.java;

// Problem: Create Binary Tree From Descriptions
// Approach 2/3: Official Editorial #2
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
public class Solution2196_CreateBinaryTreeFromDescriptions_Approach2 {

    public TreeNode createBinaryTree(int[][] descriptions) {
        // Step 1: Organize data
        Map<Integer, List<int[]>> parentToChildren = new HashMap<>();
        Set<Integer> allNodes = new HashSet<>();
        Set<Integer> children = new HashSet<>();

        for (int[] desc : descriptions) {
            int parent = desc[0];
            int child = desc[1];
            int isLeft = desc[2];

            // Store child information under parent node
            if (!parentToChildren.containsKey(parent)) {
                parentToChildren.put(parent, new ArrayList<>());
            }
            parentToChildren.get(parent).add(new int[] { child, isLeft });
            allNodes.add(parent);
            allNodes.add(child);
            children.add(child);
        }

        // Step 2: Find the root
        int rootVal = 0;
        for (int node : allNodes) {
            if (!children.contains(node)) {
                rootVal = node;
                break;
            }
        }

        // Step 3 & 4: Build the tree using DFS
        return dfs(parentToChildren, rootVal);
    }

    // DFS function to recursively build binary tree
    private TreeNode dfs(Map<Integer, List<int[]>> parentToChildren, int val) {
        // Create new TreeNode for current value
        TreeNode node = new TreeNode(val);

        // If current node has children, recursively build them
        if (parentToChildren.containsKey(val)) {
            for (int[] childInfo : parentToChildren.get(val)) {
                int child = childInfo[0];
                int isLeft = childInfo[1];

                // Attach child node based on isLeft flag
                if (isLeft == 1) {
                    node.left = dfs(parentToChildren, child);
                } else {
                    node.right = dfs(parentToChildren, child);
                }
            }
        }

        return node;
    }
}
