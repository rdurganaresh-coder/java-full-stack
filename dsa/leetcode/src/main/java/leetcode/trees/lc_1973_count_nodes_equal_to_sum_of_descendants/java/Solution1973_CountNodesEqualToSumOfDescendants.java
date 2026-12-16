package leetcode.trees.lc_1973_count_nodes_equal_to_sum_of_descendants.java;

// Problem: Count Nodes Equal to Sum of Descendants
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/count-nodes-equal-to-sum-of-descendants/

import java.util.*;

public class Solution1973_CountNodesEqualToSumOfDescendants {
    int count;
    
    private long countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        
        long left = countNodes(root.left);
        long right = countNodes(root.right);
        
        if (root.val == left + right) {
            count++;
        }
        
        return left + right + root.val;
    }
    
    public int equalToDescendants(TreeNode root) {
        countNodes(root);
        return count;
    }
}
