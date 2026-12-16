package leetcode.trees.lc_0109_convert_sorted_list_to_binary_search_tree.java;

// Problem: Convert Sorted List to Binary Search Tree
// Approach 1/1: Beats 100% || Best Interview Approach 🔥 || Notes++
// Source: https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #109 - Convert Sorted List to Binary Search Tree (Medium)
 *
 * Given the head of a singly linked list where elements are sorted in ascending order, convert it to a
 * height-balanced binary search tree.
 *
 * Example 1:
 *
 * Input: head = [-10,-3,0,5,9]
 * Output: [0,-3,9,-10,null,5]
 * Explanation: One possible answer is [0,-3,9,-10,null,5], which represents the shown height balanced BST.
 *
 * Example 2:
 *
 * Input: head = []
 * Output: []
 *
 * Constraints:
 *
 * - The number of nodes in head is in the range [0, 2 * 10^4].
 *
 * - -10^5 <= Node.val <= 10^5
 */
public class Solution0109_ConvertSortedListToBinarySearchTree {
    public TreeNode sortedListToBST(ListNode head) {
        if(head==null) return null;
        if(head.next==null) return new TreeNode(head.val);
        ListNode slow=head,fast=head,slow_Prev=null;
        while(fast!=null && fast.next!=null){
            slow_Prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        TreeNode root = new TreeNode(slow.val);//Making A Root Node
        slow_Prev.next = null;//Braeking The Link For L1
        root.left = sortedListToBST(head);
        root.right = sortedListToBST(slow.next);
        return root;
    }
}
