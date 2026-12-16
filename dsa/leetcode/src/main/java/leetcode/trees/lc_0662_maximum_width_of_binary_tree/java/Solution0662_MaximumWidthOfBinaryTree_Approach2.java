package leetcode.trees.lc_0662_maximum_width_of_binary_tree.java;

// Problem: Maximum Width of Binary Tree
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/maximum-width-of-binary-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #662 - Maximum Width of Binary Tree (Medium)
 *
 * Given the root of a binary tree, return the maximum width of the given tree.
 *
 * The maximum width of a tree is the maximum width among all levels.
 *
 * The width of one level is defined as the length between the end-nodes (the leftmost and rightmost non-
 * null nodes), where the null nodes between the end-nodes that would be present in a complete binary tree
 * extending down to that level are also counted into the length calculation.
 *
 * It is guaranteed that the answer will in the range of a 32-bit signed integer.
 *
 * Example 1:
 *
 * Input: root = [1,3,2,5,3,null,9]
 * Output: 4
 * Explanation: The maximum width exists in the third level with length 4 (5,3,null,9).
 *
 * Example 2:
 *
 * Input: root = [1,3,2,5,null,null,9,6,null,7]
 * Output: 7
 * Explanation: The maximum width exists in the fourth level with length 7 (6,null,null,null,null,null,7).
 *
 * Example 3:
 *
 * Input: root = [1,3,2,5]
 * Output: 2
 * Explanation: The maximum width exists in the second level with length 2 (3,2).
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 3000].
 *
 * - -100 <= Node.val <= 100
 */
public class Solution0662_MaximumWidthOfBinaryTree_Approach2 {
    public int widthOfBinaryTree(TreeNode root) {
        int res = 0;
        Queue<tuple> q = new LinkedList<>();
        q.add(new tuple(root, 1, 0));
        int prevLevel = 0, prevNum = 1;

        while(!q.isEmpty()){
            tuple curr = q.poll();
            TreeNode node = curr.node;
            int num = curr.num, level = curr.level;

            if(level > prevLevel){
                prevLevel = level;
                prevNum = num;
            }
            res = Math.max(res, num - prevNum + 1);
            if(node.left != null)
                q.add(new tuple(node.left, num*2, level + 1));
            if(node.right != null)
                q.add(new tuple(node.right, num*2 + 1, level + 1));    
        }
        return res;
    }
}
class tuple{
    TreeNode node;
    int num;
    int level;

    public tuple(TreeNode node, int num, int level){
        this.node = node;
        this.num = num;
        this.level = level;
    }
}
