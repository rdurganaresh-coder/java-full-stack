package leetcode.linked_list.lc_0019_remove_nth_node_from_end_of_list.java;

// Problem: Remove Nth Node From End of List
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/remove-nth-node-from-end-of-list/

import java.util.*;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

//         Using Two Pointer Approach:
//         Take a pointer second and put it at (n+1)th position from the beginning
//         Take pointer first and move it forward till second reaches Last Node and second.next points to null
//         At that point we would have reached the (n-1)th node from the end using the pointer first
//         Unlink or Skip that node

/**
 * [PROBLEM STATEMENT]
 * #19 - Remove Nth Node From End of List (Medium)
 *
 * Given the head of a linked list, remove the n^th node from the end of the list and return its head.
 *
 * Example 1:
 *
 * Input: head = [1,2,3,4,5], n = 2
 * Output: [1,2,3,5]
 *
 * Example 2:
 *
 * Input: head = [1], n = 1
 * Output: []
 *
 * Example 3:
 *
 * Input: head = [1,2], n = 1
 * Output: [1]
 *
 * Constraints:
 *
 * - The number of nodes in the list is sz.
 *
 * - 1 <= sz <= 30
 *
 * - 0 <= Node.val <= 100
 *
 * - 1 <= n <= sz
 *
 * Follow up: Could you do this in one pass?
 */
public class Solution0019_RemoveNthNodeFromEndOfList_Approach3 {

    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null || head.next == null) return null;

        ListNode temp = new ListNode(0);
        temp.next = head;
        ListNode first = temp, second = temp;

        while (n > 0) {
            second = second.next;
            n--;
        }

        while (second.next != null) {
            second = second.next;
            first = first.next;
        }

        first.next = first.next.next;
        return temp.next;
    }
}
