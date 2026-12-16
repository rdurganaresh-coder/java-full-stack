package leetcode.linked_list.lc_0082_remove_duplicates_from_sorted_list_ii.java;

// Problem: Remove Duplicates from Sorted List II
// Approach 1/3: [Beats 100% 🔥] | Easiest Explanation for Beginners 🚀 | Java, Python, C++, JavaScript
// Source: https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #82 - Remove Duplicates from Sorted List II (Medium)
 *
 * You are given the head of a sorted linked list.
 *
 * Delete all nodes that have duplicate numbers, leaving only distinct numbers from the original list.
 *
 * Return the linked list sorted as well.
 *
 * Example 1:
 *
 * Input: head = [1,2,3,3,4,4,5]
 * Output: [1,2,5]
 *
 * Example 2:
 *
 * Input: head = [1,1,1,2,3]
 * Output: [2,3]
 *
 * Constraints:
 *
 * - The number of nodes in the list is in the range [0, 300].
 *
 * - -100 <= Node.val <= 100
 *
 * - The list is guaranteed to be sorted in ascending order.
 */
public class Solution0082_RemoveDuplicatesFromSortedListIi_Approach1 {
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode dummy = new ListNode(-1); // Dummy node to handle head removals
        dummy.next = head;
        ListNode prev = dummy;
        ListNode cur = head;

        while (cur != null && cur.next != null) {
            if (cur.val == cur.next.val) {
                // Skip all nodes with the same value
                while (cur.next != null && cur.val == cur.next.val) {
                    cur = cur.next;
                }
                prev.next = cur.next; // Remove duplicates
            } else {
                prev = prev.next; // Move to next distinct node
            }
            cur = cur.next;
        }

        return dummy.next;
    }
}
