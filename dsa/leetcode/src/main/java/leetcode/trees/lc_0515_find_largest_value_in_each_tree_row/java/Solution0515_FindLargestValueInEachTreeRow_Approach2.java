package leetcode.trees.lc_0515_find_largest_value_in_each_tree_row.java;

// Problem: Find Largest Value in Each Tree Row
// Approach 2/3: Official Editorial #2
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
public class Solution0515_FindLargestValueInEachTreeRow_Approach2 {
    List<Integer> ans;
    
    public List<Integer> largestValues(TreeNode root) {
        ans = new ArrayList<Integer>();
        dfs(root, 0);
        return ans;
    }
    
    public void dfs(TreeNode node, int depth) {
        if (node == null) {
            return;
        }
        
        if (depth == ans.size()) {
            ans.add(node.val);
        } else {
            ans.set(depth, Math.max(ans.get(depth), node.val));
        }
        
        dfs(node.left, depth + 1);
        dfs(node.right, depth + 1);
    }
}
