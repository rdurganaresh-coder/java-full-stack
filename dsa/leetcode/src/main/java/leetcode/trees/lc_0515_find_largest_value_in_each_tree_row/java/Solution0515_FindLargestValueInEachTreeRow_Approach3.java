package leetcode.trees.lc_0515_find_largest_value_in_each_tree_row.java;

// Problem: Find Largest Value in Each Tree Row
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/find-largest-value-in-each-tree-row/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #515 - Find Largest Value in Each Tree Row (Medium)
 *
 * Given the root of a binary tree, return an array of the largest value in each row of the tree (0-indexed).
 *
 * Example 1:
 *
 * Input: root = [1,3,2,5,3,null,9]
 * Output: [1,3,9]
 *
 * Example 2:
 *
 * Input: root = [1,2,3]
 * Output: [1,3]
 *
 * Constraints:
 *
 * - The number of nodes in the tree will be in the range [0, 10^4].
 *
 * - -2^31 <= Node.val <= 2^31 - 1
 */
public class Solution0515_FindLargestValueInEachTreeRow_Approach3 {
    public List<Integer> largestValues(TreeNode root) {
        if (root == null) {
            return new ArrayList<Integer>();
        }
        
        List<Integer> ans = new ArrayList<>();
        Stack<Pair<TreeNode, Integer>> stack = new Stack<>();
        stack.push(new Pair<>(root, 0));
        
        while (!stack.isEmpty()) {
            Pair<TreeNode, Integer> pair = stack.pop();
            TreeNode node = pair.getKey();
            int depth = pair.getValue();
            
            if (depth == ans.size()) {
                ans.add(node.val);
            } else {
                ans.set(depth, Math.max(ans.get(depth), node.val));
            }
            
            if (node.left != null) {
                stack.push(new Pair<>(node.left, depth + 1));
            }
            
            if (node.right != null) {
                stack.push(new Pair<>(node.right, depth + 1));
            }
        }
        
        return ans;
    }
}
