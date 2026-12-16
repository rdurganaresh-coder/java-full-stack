package leetcode.linked_list.lc_1721_swapping_nodes_in_a_linked_list.java;

// Problem: Swapping Nodes in a Linked List
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/swapping-nodes-in-a-linked-list/

import java.util.*;

/*----------------------------
  Time Complexity : O(n)
  Space Complexity : O(1)
----------------------------*/  
/**
 * [PROBLEM STATEMENT]
 * #1721 - Swapping Nodes in a Linked List (Medium)
 *
 * You are given the head of a linked list, and an integer k.
 *
 * Return the head of the linked list after swapping the values of the k^th node from the beginning and the
 * k^th node from the end (the list is 1-indexed).
 *
 * Example 1:
 *
 * Input: head = [1,2,3,4,5], k = 2
 * Output: [1,4,3,2,5]
 *
 * Example 2:
 *
 * Input: head = [7,9,6,6,7,8,3,0,9,5], k = 5
 * Output: [7,9,6,6,8,7,3,0,9,5]
 *
 * Constraints:
 *
 * - The number of nodes in the list is n.
 *
 * - 1 <= k <= n <= 10^5
 *
 * - 0 <= Node.val <= 100
 */
public class Solution1721_SwappingNodesInALinkedList {
    public ListNode swapNodes(ListNode head, int k) {
        ListNode cur = head;
        for(int i = 0; i < k-1; i++) 
            cur = cur.next;

        ListNode left = cur;
        ListNode right = head;
        while(cur.next != null) {
            cur = cur.next;
            right = right.next;
        }

        int temp = left.val;
        left.val = right.val;
        right.val = temp;

        return head;
    }
}
