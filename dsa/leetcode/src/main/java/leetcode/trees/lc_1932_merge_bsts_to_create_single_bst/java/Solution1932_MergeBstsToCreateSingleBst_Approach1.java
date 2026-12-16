package leetcode.trees.lc_1932_merge_bsts_to_create_single_bst.java;

// Problem: Merge BSTs to Create Single BST
// Approach 1/2: BEATS 96% ✅🔥 | STEP BY STEP EXPLANATION 🔥🔥🔥 | BEST APPROACH ✅
// Source: https://leetcode.com/problems/merge-bsts-to-create-single-bst/

import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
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
public class Solution1932_MergeBstsToCreateSingleBst_Approach1 {
    ArrayList<Integer> arr = new ArrayList<>();
    public TreeNode canMerge(List<TreeNode> trees) {
        
        if(trees.size() == 1) return trees.get(0);
        TreeNode parent = null;
        HashMap<Integer, TreeNode> map = new HashMap<>();
        HashSet<Integer> children = new HashSet<>();
        // Putting all children nodes in a hashset
        for(int i = 0; i< trees.size(); i++){
            TreeNode temp = trees.get(i);
            if(temp.left != null){
                children.add(temp.left.val);
            }
            if(temp.right != null){
                children.add(temp.right.val);
            }
            
        }
        //Getting Parent
        for(int i=0; i< trees.size(); i++){
            TreeNode temp = trees.get(i);

            if(!children.contains(temp.val)){
                if(parent != null) return null;
                parent = temp;
            }
        }
        for(int i = 0; i<trees.size(); i++){
            TreeNode temp = trees.get(i);
            map.put(temp.val, temp);
        }
        helper(parent, map);
        if(map.size() != 1) return null;
        validate(parent);
        for(int i = 1; i< arr.size(); i++){
            if(arr.get(i) <= arr.get(i-1)) return null;
        }
        
        return parent;
    }

    public TreeNode helper(TreeNode root, HashMap<Integer, TreeNode> map){
        if(root == null) return null;

        if(root.left != null && map.containsKey(root.left.val)){
            root.left = map.get(root.left.val);
            map.remove(root.left.val);
            helper(root.left, map);
        }
        if(root.right!= null && map.containsKey(root.right.val)){
            root.right = map.get(root.right.val);
            map.remove(root.right.val);
            helper(root.right, map);
        }
        return root;
    }
    public void validate(TreeNode root){
        if(root == null) return;

        validate(root.left);
        arr.add(root.val);
        validate(root.right);

    }
    
}
