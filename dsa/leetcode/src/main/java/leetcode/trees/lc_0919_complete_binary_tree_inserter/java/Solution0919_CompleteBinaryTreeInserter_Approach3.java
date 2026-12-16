package leetcode.trees.lc_0919_complete_binary_tree_inserter.java;

// Problem: Complete Binary Tree Inserter
// Approach 3/3: ⬆️↙️↘️BFS(root,left,right) | simple | easy
// Source: https://leetcode.com/problems/complete-binary-tree-inserter/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #919 - Complete Binary Tree Inserter (Medium)
 *
 * A complete binary tree is a binary tree in which every level, except possibly the last, is completely
 * filled, and all nodes are as far left as possible.
 *
 * Design an algorithm to insert a new node to a complete binary tree keeping it complete after the insertion.
 *
 * Implement the CBTInserter class:
 *
 * - CBTInserter(TreeNode root) Initializes the data structure with the root of the complete binary tree.
 *
 * - int insert(int v) Inserts a TreeNode into the tree with value Node.val == val so that the tree remains
 * complete, and returns the value of the parent of the inserted TreeNode.
 *
 * - TreeNode get_root() Returns the root node of the tree.
 *
 * Example 1:
 *
 * Input
 * ["CBTInserter", "insert", "insert", "get_root"]
 * [[[1, 2]], [3], [4], []]
 * Output
 * [null, 1, 2, [1, 2, 3, 4]]
 *
 * Explanation
 * CBTInserter cBTInserter = new CBTInserter([1, 2]);
 * cBTInserter.insert(3);  // return 1
 * cBTInserter.insert(4);  // return 2
 * cBTInserter.get_root(); // return [1, 2, 3, 4]
 *
 * Constraints:
 *
 * - The number of nodes in the tree will be in the range [1, 1000].
 *
 * - 0 <= Node.val <= 5000
 *
 * - root is a complete binary tree.
 *
 * - 0 <= val <= 5000
 *
 * - At most 10^4 calls will be made to insert and get_root.
 */
public class Solution0919_CompleteBinaryTreeInserter_Approach3 {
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
    class CBTInserter {
        TreeNode parent;
        public CBTInserter(TreeNode root) {
           parent = root;
        }
        
        public int insert(int val) {
            TreeNode root = parent;
            Queue<TreeNode> queue = new LinkedList<>();
    
            queue.offer(root);
            TreeNode newNode = new TreeNode(val);
            while(!queue.isEmpty()){
                int size = queue.size();
    
                for(int i =0;i<size;i++){
                    TreeNode temp = queue.poll();
                    if(temp == null){
                        temp = newNode;
                        return temp.val;
                    }else if(temp.left == null){
                        temp.left = newNode;
                        return temp.val;
                    }else if(temp.right == null){
                        temp.right = newNode;
                        return temp.val;
                    }else
                    {
                        queue.offer(temp.left);
                        queue.offer(temp.right);
                    }
                }
            }
            return -1;
        }
        
        public TreeNode get_root() {
            return parent;
        }
    }
    
    /**
     * Your CBTInserter object will be instantiated and called as such:
     * CBTInserter obj = new CBTInserter(root);
     * int param_1 = obj.insert(val);
     * TreeNode param_2 = obj.get_root();
     */
}
