package leetcode.trees.lc_0129_sum_root_to_leaf_numbers.java;

// Problem: Sum Root to Leaf Numbers
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/sum-root-to-leaf-numbers/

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
// solution from the video
/**
 * [PROBLEM STATEMENT]
 * #129 - Sum Root to Leaf Numbers (Medium)
 *
 * You are given the root of a binary tree containing digits from 0 to 9 only.
 *
 * Each root-to-leaf path in the tree represents a number.
 *
 * - For example, the root-to-leaf path 1 -> 2 -> 3 represents the number 123.
 *
 * Return the total sum of all root-to-leaf numbers. Test cases are generated so that the answer will fit in
 * a 32-bit integer.
 *
 * A leaf node is a node with no children.
 *
 * Example 1:
 *
 * Input: root = [1,2,3]
 * Output: 25
 * Explanation:
 * The root-to-leaf path 1->2 represents the number 12.
 * The root-to-leaf path 1->3 represents the number 13.
 * Therefore, sum = 12 + 13 = 25.
 *
 * Example 2:
 *
 * Input: root = [4,9,0,5,1]
 * Output: 1026
 * Explanation:
 * The root-to-leaf path 4->9->5 represents the number 495.
 * The root-to-leaf path 4->9->1 represents the number 491.
 * The root-to-leaf path 4->0 represents the number 40.
 * Therefore, sum = 495 + 491 + 40 = 1026.
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 1000].
 *
 * - 0 <= Node.val <= 9
 *
 * - The depth of the tree will not exceed 10.
 */
public class Solution0129_SumRootToLeafNumbers_Approach2 {
    /*
        Time complexity: O(V) where V is the number of vertices
        Space complexity: O(h) where h is the height of the tree
    */

    public int sumNumbers(TreeNode root) {
        // track the sum that we want to add
        int solution = 0;

        // execute a dfs to find the leaf nodes
        solution = findLeafNodes(root, solution);

        // return the solution
        return solution;
    }

    // dfs method
    public int findLeafNodes(TreeNode node, int currentPath){
        // base case, if no node then return 0
        if(node==null){
            return 0;
        }

        // add the current node value to the currentPath (move decimal to right by 1 and add)
        currentPath = (currentPath * 10) + node.val;

        // if we are at a non-null node, check if it is a leaf
        if(node.left==null && node.right==null){
            // return the solution
            return currentPath;
        }

        // check find the leaf nodes on the left and right
        return findLeafNodes(node.left, currentPath) + findLeafNodes(node.right, currentPath);
    }
}

// solution using strings
class Solution {
    /*
        Time complexity: O(V) where V is the number of vertices
        Space complexity: O(V) where V is the number of vertices
    */

    // keep track of the different root to node values as a string
    List<String> rootToLeafs = new ArrayList<String>();

    public int sumNumbers(TreeNode root) {
        // track the sum that we want to add
        int solution = 0;

        String currentPath = "";

        // execute a dfs to find the leaf nodes
        findLeafNodes(root, currentPath);

        // loop through all the paths, convert to int, add to solution
        for(String curr:rootToLeafs){
            // save the current string as an integer
            int currentVal = Integer.parseInt(curr);

            // add the current value to the solution
            solution+=currentVal;
        }

        // return the solution
        return solution;
    }

    // dfs method
    public void findLeafNodes(TreeNode node, String currentPath){
        // base case, if no node then return
        if(node==null){
            return;
        }

        // add the current node value to the currentPath string
        currentPath+=Integer.toString(node.val);

        // check the left most value
        findLeafNodes(node.left, currentPath);

        // check the right most value
        findLeafNodes(node.right, currentPath);

        // if we are at a non-null node, check if it is a leaf
        if(node.left==null && node.right==null){
            // add the currentPath to the arraylist
            rootToLeafs.add(currentPath);
        }
    }
}
