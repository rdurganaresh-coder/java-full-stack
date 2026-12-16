package leetcode.trees.lc_1361_validate_binary_tree_nodes.java;

// Problem: Validate Binary Tree Nodes
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/validate-binary-tree-nodes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1361 - Validate Binary Tree Nodes (Medium)
 *
 * You have n binary tree nodes numbered from 0 to n - 1 where node i has two children leftChild[i] and
 * rightChild[i], return true if and only if all the given nodes form exactly one valid binary tree.
 *
 * If node i has no left child then leftChild[i] will equal -1, similarly for the right child.
 *
 * Note that the nodes have no values and that we only use the node numbers in this problem.
 *
 * Example 1:
 *
 * Input: n = 4, leftChild = [1,-1,3,-1], rightChild = [2,-1,-1,-1]
 * Output: true
 *
 * Example 2:
 *
 * Input: n = 4, leftChild = [1,-1,3,-1], rightChild = [2,3,-1,-1]
 * Output: false
 *
 * Example 3:
 *
 * Input: n = 2, leftChild = [1,0], rightChild = [-1,-1]
 * Output: false
 *
 * Constraints:
 *
 * - n == leftChild.length == rightChild.length
 *
 * - 1 <= n <= 10^4
 *
 * - -1 <= leftChild[i], rightChild[i] <= n - 1
 */
public class Solution1361_ValidateBinaryTreeNodes_Approach3 {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        int root = findRoot(n, leftChild, rightChild);
        if (root == -1) {
            return false;
        }
        
        Set<Integer> seen = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        seen.add(root);
        queue.add(root);
        
        while (!queue.isEmpty()) {
            int node = queue.remove();
            int[] children = {leftChild[node], rightChild[node]};
            
            for (int child : children) {
                if (child != -1) {
                    if (seen.contains(child)) {
                        return false;
                    }
                    
                    queue.add(child);
                    seen.add(child);
                }
            }
            
        }
        
        return seen.size() == n;
    }
    
    public int findRoot(int n, int[] left, int[] right) {
        Set<Integer> children = new HashSet<>();
        for (int node : left) {
            children.add(node);
        }
        
        for (int node : right) {
            children.add(node);
        }
        
        for (int i = 0; i < n; i++) {
            if (!children.contains(i)) {
                return i;
            }
        }
        
        return -1;
    }
}
