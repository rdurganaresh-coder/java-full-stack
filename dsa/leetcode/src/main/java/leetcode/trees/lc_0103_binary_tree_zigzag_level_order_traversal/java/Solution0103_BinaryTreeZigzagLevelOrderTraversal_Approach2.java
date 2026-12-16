package leetcode.trees.lc_0103_binary_tree_zigzag_level_order_traversal.java;

// Problem: Binary Tree Zigzag Level Order Traversal
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #103 - Binary Tree Zigzag Level Order Traversal (Medium)
 *
 * Given the root of a binary tree, return the zigzag level order traversal of its nodes' values. (i.e.,
 * from left to right, then right to left for the next level and alternate between).
 *
 * Example 1:
 *
 * Input: root = [3,9,20,null,null,15,7]
 * Output: [[3],[20,9],[15,7]]
 *
 * Example 2:
 *
 * Input: root = [1]
 * Output: [[1]]
 *
 * Example 3:
 *
 * Input: root = []
 * Output: []
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 2000].
 *
 * - -100 <= Node.val <= 100
 */
public class Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach2 {
    boolean reverse = false; // flag to detrmine the direction left or right
    List<List<Integer>> sol = new ArrayList<List<Integer>>();
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if(root == null){return sol;}
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while( !queue.isEmpty()){  
            List<Integer> temp = new ArrayList<Integer>();
            int size =queue.size();
            for(int i=0; i < size; i++){
                TreeNode node = queue.poll();
                temp.add(node.val);
                if(node.left != null){
                    queue.add(node.left);
                }
                if(node.right != null){
                    queue.add(node.right);
                }
            }
            if(reverse){
                Collections.reverse(temp);
            }
            reverse = !reverse;
            sol.add(temp);
        }
        return sol;
    }

}
