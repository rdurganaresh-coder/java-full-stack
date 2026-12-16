package leetcode.linked_list.lc_0203_remove_linked_list_elements.java;

// Problem: Remove Linked List Elements
// Approach 1/2: 【Video】Dummy Pointer
// Source: https://leetcode.com/problems/remove-linked-list-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #203 - Remove Linked List Elements (Easy)
 *
 * Given the head of a linked list and an integer val, remove all the nodes of the linked list that has
 * Node.val == val, and return the new head.
 *
 * Example 1:
 *
 * Input: head = [1,2,6,3,4,5,6], val = 6
 * Output: [1,2,3,4,5]
 *
 * Example 2:
 *
 * Input: head = [], val = 1
 * Output: []
 *
 * Example 3:
 *
 * Input: head = [7,7,7,7], val = 7
 * Output: []
 *
 * Constraints:
 *
 * - The number of nodes in the list is in the range [0, 10^4].
 *
 * - 1 <= Node.val <= 50
 *
 * - 0 <= val <= 50
 */
public class Solution0203_RemoveLinkedListElements_Approach1 {
    public ListNode removeElements(ListNode head, int val) {
        ListNode ans = new ListNode(0, head);
        ListNode dummy = ans;

        while (dummy != null) {
            while (dummy.next != null && dummy.next.val == val) {
                dummy.next = dummy.next.next;
            }
            dummy = dummy.next;
        }

        return ans.next;        
    }
}
