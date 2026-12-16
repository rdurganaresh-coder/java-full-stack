package leetcode.linked_list.lc_0143_reorder_list.java;

// Problem: Reorder List
// Approach 1/3: 【Video】3 steps to solve the question
// Source: https://leetcode.com/problems/reorder-list/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #143 - Reorder List (Medium)
 *
 * You are given the head of a singly linked-list. The list can be represented as:
 *
 * L_0 -> L_1 -> ... -> L_n - 1 -> L_n
 *
 * Reorder the list to be on the following form:
 *
 * L_0 -> L_n -> L_1 -> L_n - 1 -> L_2 -> L_n - 2 -> ...
 *
 * You may not modify the values in the list's nodes. Only nodes themselves may be changed.
 *
 * Example 1:
 *
 * Input: head = [1,2,3,4]
 * Output: [1,4,2,3]
 *
 * Example 2:
 *
 * Input: head = [1,2,3,4,5]
 * Output: [1,5,2,4,3]
 *
 * Constraints:
 *
 * - The number of nodes in the list is in the range [1, 5 * 10^4].
 *
 * - 1 <= Node.val <= 1000
 */
public class Solution0143_ReorderList_Approach1 {
    public void reorderList(ListNode head) {
        if (head == null) return;

        // Step 1: Find the middle of the list
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse the second half of the list
        ListNode second = slow.next;
        slow.next = null;
        ListNode node = null;

        while (second != null) {
            ListNode temp = second.next;
            second.next = node;
            node = second;
            second = temp;
        }

        // Step 3: Merge the two halves
        ListNode first = head;
        second = node;

        while (second != null) {
            ListNode temp1 = first.next, temp2 = second.next;
            first.next = second;
            second.next = temp1;
            first = temp1;
            second = temp2;
        }        
    }
}
