package leetcode.trees.lc_0501_find_mode_in_binary_search_tree.java;

// Problem: Find Mode in Binary Search Tree
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/find-mode-in-binary-search-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #501 - Find Mode in Binary Search Tree (Easy)
 *
 * Given the root of a binary search tree (BST) with duplicates, return all the mode(s) (i.e., the most
 * frequently occurred element) in it.
 *
 * If the tree has more than one mode, return them in any order.
 *
 * Assume a BST is defined as follows:
 *
 * - The left subtree of a node contains only nodes with keys less than or equal to the node's key.
 *
 * - The right subtree of a node contains only nodes with keys greater than or equal to the node's key.
 *
 * - Both the left and right subtrees must also be binary search trees.
 *
 * Example 1:
 *
 * Input: root = [1,null,2,2]
 * Output: [2]
 *
 * Example 2:
 *
 * Input: root = [0]
 * Output: [0]
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 10^4].
 *
 * - -10^5 <= Node.val <= 10^5
 *
 * Follow up: Could you do that without using any extra space? (Assume that the implicit stack space
 * incurred due to recursion does not count).
 */
public class Solution0501_FindModeInBinarySearchTree_Approach2 {
    public int[] findMode(TreeNode root) {
        Map<Integer, Integer> counter = new HashMap();
        Stack<TreeNode> stack = new Stack();
        stack.push(root);
        
        while (!stack.empty()) {
            TreeNode node = stack.pop();
            
            counter.put(node.val, counter.getOrDefault(node.val, 0) + 1);
            if (node.left != null) {
                stack.push(node.left);
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }
        
        
        int maxFreq = 0;
        for (int key : counter.keySet()) {
            maxFreq = Math.max(maxFreq, counter.get(key));
        }
        
        List<Integer> ans = new ArrayList();
        for (int key : counter.keySet()) {
            if (counter.get(key) == maxFreq) {
                ans.add(key);
            }
        }
        
        int[] result = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            result[i] = ans.get(i);
        }
        
        return result;
    }
}
