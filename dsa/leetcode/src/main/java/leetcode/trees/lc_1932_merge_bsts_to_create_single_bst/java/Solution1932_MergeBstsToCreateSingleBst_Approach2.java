package leetcode.trees.lc_1932_merge_bsts_to_create_single_bst.java;

// Problem: Merge BSTs to Create Single BST
// Approach 2/2: Easy-to-Understand Java Solution | Intuitive Approach
// Source: https://leetcode.com/problems/merge-bsts-to-create-single-bst/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1932 - Merge BSTs to Create Single BST (Hard)
 *
 * You are given n BST (binary search tree) root nodes for n separate BSTs stored in an array trees
 * (0-indexed). Each BST in trees has at most 3 nodes, and no two roots have the same value. In one
 * operation, you can:
 *
 * - Select two distinct indices i and j such that the value stored at one of the leaves of trees[i] is
 * equal to the root value of trees[j].
 *
 * - Replace the leaf node in trees[i] with trees[j].
 *
 * - Remove trees[j] from trees.
 *
 * Return the root of the resulting BST if it is possible to form a valid BST after performing n - 1
 * operations, or null if it is impossible to create a valid BST.
 *
 * A BST (binary search tree) is a binary tree where each node satisfies the following property:
 *
 * - Every node in the node's left subtree has a value strictly less than the node's value.
 *
 * - Every node in the node's right subtree has a value strictly greater than the node's value.
 *
 * A leaf is a node that has no children.
 *
 * Example 1:
 *
 * Input: trees = [[2,1],[3,2,5],[5,4]]
 * Output: [3,2,5,1,null,4]
 * Explanation:
 * In the first operation, pick i=1 and j=0, and merge trees[0] into trees[1].
 * Delete trees[0], so trees = [[3,2,5,1],[5,4]].
 *
 * In the second operation, pick i=0 and j=1, and merge trees[1] into trees[0].
 * Delete trees[1], so trees = [[3,2,5,1,null,4]].
 *
 * The resulting tree, shown above, is a valid BST, so return its root.
 *
 * Example 2:
 *
 * Input: trees = [[5,3,8],[3,2,6]]
 * Output: []
 * Explanation:
 * Pick i=0 and j=1 and merge trees[1] into trees[0].
 * Delete trees[1], so trees = [[5,3,8,2,6]].
 *
 * The resulting tree is shown above. This is the only valid operation that can be performed, but the
 * resulting tree is not a valid BST, so return null.
 *
 * Example 3:
 *
 * Input: trees = [[5,4],[3]]
 * Output: []
 * Explanation: It is impossible to perform any operations.
 *
 * Constraints:
 *
 * - n == trees.length
 *
 * - 1 <= n <= 5 * 10^4
 *
 * - The number of nodes in each tree is in the range [1, 3].
 *
 * - Each node in the input may have children but no grandchildren.
 *
 * - No two roots of trees have the same value.
 *
 * - All the trees in the input are valid BSTs.
 *
 * - 1 <= TreeNode.val <= 5 * 10^4.
 */
public class Solution1932_MergeBstsToCreateSingleBst_Approach2 {
    public TreeNode canMerge(List<TreeNode> trees) {
        // Step 1: Collect all leaf node values in a set
        Set<Integer> leafNodes = new HashSet<>();

        for(TreeNode node : trees){

            if(node.left != null){
                leafNodes.add(node.left.val);
            }

            if(node.right != null){
                leafNodes.add(node.right.val);
            }

        }

        // Step 2: Find the root node for the final BST
        TreeNode root = null;
        for(TreeNode node : trees){
            if(!leafNodes.contains(node.val)){ // Root cannot be a leaf node
                root = node;
            }
        }

        // If no root is found, merging is not possible
        if(root == null){
            return null;
        }


        Map<Integer,TreeNode> rootNodes = new HashMap<>();
        // Step 3: Add all other trees to a map for quick lookup by their root values
        for(TreeNode node : trees){
            if(node != root){ // Skip the identified root
                rootNodes.put(node.val,node);
            }
        }

        // Step 4: Merge all subtrees into the root tree
        root = mergeBST(root,rootNodes);

        // Step 5: Validate the merged tree and check if all subtrees are used
        if(validateBST(root,new int[] {-1}) && rootNodes.size() == 0){
            return root;
        }

        // Return null if the tree is not a valid BST or if some subtrees are unused
        return null;

    }

    TreeNode mergeBST(TreeNode root,Map<Integer,TreeNode> rootNodes){

        if(root == null){
            return null;
        }

        // If current node matches a subtree root, merge the subtree
        if(rootNodes.containsKey(root.val)){
            TreeNode node = rootNodes.get(root.val);

            root.left = node.left;
            root.right = node.right;

            rootNodes.remove(root.val);

        }

        root.left = mergeBST(root.left,rootNodes);
        root.right = mergeBST(root.right,rootNodes);

        return root;
    }

    boolean validateBST(TreeNode root,int []prev){
        if(root != null){

            if(! validateBST(root.left,prev)){
                return false;
            }

            if(prev[0] != -1 && root.val <= prev[0]){
                return false;
            }

            prev[0] = root.val;

            return validateBST(root.right,prev);
        }

        return true;
    }
}
