package leetcode.linked_list.lc_0143_reorder_list.java;

// Problem: Reorder List
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/reorder-list/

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
public class Solution0143_ReorderList_Approach3 {

    public void reorderList(ListNode head) {
        
        //Find middle of list using a slow and fast pointer approach
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        //Reverse the second half of the list using a tmp variable
        ListNode second = slow.next;
        ListNode prev = slow.next = null;
        while (second != null) {
            ListNode tmp = second.next;
            second.next = prev;
            prev = second;
            second = tmp;
        }

        //Re-assign the pointers to match the pattern
        ListNode first = head;
        second = prev;
        while (second != null) {
            ListNode tmp1 = first.next;
            ListNode tmp2 = second.next;
            first.next = second;
            second.next = tmp1;
            first = tmp1;
            second = tmp2;
        }
    }
}
