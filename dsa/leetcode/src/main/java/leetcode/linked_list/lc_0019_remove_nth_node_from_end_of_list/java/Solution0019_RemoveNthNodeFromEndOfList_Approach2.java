package leetcode.linked_list.lc_0019_remove_nth_node_from_end_of_list.java;

// Problem: Remove Nth Node From End of List
// Approach 2/3: [Beats 100%🔥] | One Pass Solution 🚀 | Java, C++, Python, JavaScript
// Source: https://leetcode.com/problems/remove-nth-node-from-end-of-list/

import java.util.*;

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
public class Solution0019_RemoveNthNodeFromEndOfList_Approach2 {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // Handle single node list
        if (head.next == null) return null;
        
        ListNode ptr = head;
        ListNode temp = head;
        
        // Move ptr forward n times to create the gap
        int i = 1;
        while (i <= n) {
            ptr = ptr.next; 
            i++;
        }
        
        // If ptr becomes null, we need to remove the head
        if (ptr == null) return head.next;
        
        // Move both until ptr reaches the last node
        while (ptr.next != null) {
            ptr = ptr.next;
            temp = temp.next;
        } 
        
        // Skip the nth node from the end
        if (temp.next != null) {
            temp.next = temp.next.next;
        }
        
        return head;
    }
}
