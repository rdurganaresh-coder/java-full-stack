package leetcode.trees.lc_0872_leaf_similar_trees.java;

// Problem: Leaf-Similar Trees
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/leaf-similar-trees/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #872 - Leaf-Similar Trees (Easy)
 *
 * Consider all the leaves of a binary tree, from left to right order, the values of those leaves form a
 * leaf value sequence.
 *
 * For example, in the given tree above, the leaf value sequence is (6, 7, 4, 9, 8).
 *
 * Two binary trees are considered leaf-similar if their leaf value sequence is the same.
 *
 * Return true if and only if the two given trees with head nodes root1 and root2 are leaf-similar.
 *
 * Example 1:
 *
 * Input: root1 = [3,5,1,6,2,9,8,null,null,7,4], root2 = [3,5,1,6,7,4,2,null,null,null,null,null,null,9,8]
 * Output: true
 *
 * Example 2:
 *
 * Input: root1 = [1,2,3], root2 = [1,3,2]
 * Output: false
 *
 * Constraints:
 *
 * - The number of nodes in each tree will be in the range [1, 200].
 *
 * - Both of the given trees will have values in the range [0, 200].
 */
public class Solution0872_LeafSimilarTrees_Approach2 {
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> ls1 = new ArrayList<>();
        ArrayList<Integer> ls2 = new ArrayList<>();
        tree(root1, ls1);
        tree(root2, ls2);
        return ls1.equals(ls2);
    }
    private void tree(TreeNode root, List<Integer> ls){
        if(root == null)
            return;
        if(root.left == null && root.right == null)
            ls.add(root.val);
        tree(root.left, ls);
        tree(root.right, ls);        
    }
}
