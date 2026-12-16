package leetcode.trees.lc_2196_create_binary_tree_from_descriptions.java;

// Problem: Create Binary Tree From Descriptions
// Approach 1/3: Official Editorial #1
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
public class Solution2196_CreateBinaryTreeFromDescriptions_Approach1 {

    public TreeNode createBinaryTree(int[][] descriptions) {
        // Sets to track unique children and parents
        Set<Integer> children = new HashSet<>(), parents = new HashSet<>();
        // Map to store parent to children relationships
        Map<Integer, List<int[]>> parentToChildren = new HashMap<>();

        // Build graph from parent to child, and add nodes to HashSets
        for (int[] d : descriptions) {
            int parent = d[0], child = d[1], isLeft = d[2];
            parents.add(parent);
            parents.add(child);
            children.add(child);
            parentToChildren
                .computeIfAbsent(parent, l -> new ArrayList<>())
                .add(new int[] { child, isLeft });
        }

        // Find the root node by checking which node is in parents but not in children
        parents.removeAll(children);
        TreeNode root = new TreeNode(parents.iterator().next());

        // Starting from root, use BFS to construct binary tree
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode parent = queue.poll();
            // Iterate over children of current parent
            for (int[] childInfo : parentToChildren.getOrDefault(
                parent.val,
                Collections.emptyList()
            )) {
                int childValue = childInfo[0], isLeft = childInfo[1];
                TreeNode child = new TreeNode(childValue);
                queue.offer(child);
                // Attach child node to its parent based on isLeft flag
                if (isLeft == 1) {
                    parent.left = child;
                } else {
                    parent.right = child;
                }
            }
        }

        return root;
    }
}
