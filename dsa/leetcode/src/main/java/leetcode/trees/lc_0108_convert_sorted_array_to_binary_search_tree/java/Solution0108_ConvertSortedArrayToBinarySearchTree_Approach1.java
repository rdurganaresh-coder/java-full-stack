package leetcode.trees.lc_0108_convert_sorted_array_to_binary_search_tree.java;

// Problem: Convert Sorted Array to Binary Search Tree
// Approach 1/2: 【Video】Find middle of Tree or Subtree!
// Source: https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #108 - Convert Sorted Array to Binary Search Tree (Easy)
 *
 * Given an integer array nums where the elements are sorted in ascending order, convert it to a height-
 * balanced binary search tree.
 *
 * Example 1:
 *
 * Input: nums = [-10,-3,0,5,9]
 * Output: [0,-3,9,-10,null,5]
 * Explanation: [0,-10,5,null,-3,null,9] is also accepted:
 *
 * Example 2:
 *
 * Input: nums = [1,3]
 * Output: [3,1]
 * Explanation: [1,null,3] and [3,1] are both height-balanced BSTs.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^4
 *
 * - -10^4 <= nums[i] <= 10^4
 *
 * - nums is sorted in a strictly increasing order.
 */
public class Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1 {
    public TreeNode sortedArrayToBST(int[] nums) {
        return convert(nums, 0, nums.length - 1);        
    }

    private TreeNode convert(int[] nums, int left, int right) {
        if (left > right) {
            return null;
        }
        
        int mid = left + (right - left) / 2;
        
        TreeNode node = new TreeNode(nums[mid]);
        
        node.left = convert(nums, left, mid - 1);
        node.right = convert(nums, mid + 1, right);
        
        return node;
    }    
}
