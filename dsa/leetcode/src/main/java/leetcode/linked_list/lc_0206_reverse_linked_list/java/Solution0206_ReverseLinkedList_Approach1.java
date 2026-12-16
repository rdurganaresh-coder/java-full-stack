package leetcode.linked_list.lc_0206_reverse_linked_list.java;

// Problem: Reverse Linked List
// Approach 1/3: 【Video】Solution with visualization
// Source: https://leetcode.com/problems/reverse-linked-list/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #206 - Reverse Linked List (Easy)
 *
 * Given the head of a singly linked list, reverse the list, and return the reversed list.
 *
 * Example 1:
 *
 * Input: head = [1,2,3,4,5]
 * Output: [5,4,3,2,1]
 *
 * Example 2:
 *
 * Input: head = [1,2]
 * Output: [2,1]
 *
 * Example 3:
 *
 * Input: head = []
 * Output: []
 *
 * Constraints:
 *
 * - The number of nodes in the list is the range [0, 5000].
 *
 * - -5000 <= Node.val <= 5000
 *
 * Follow up: A linked list can be reversed either iteratively or recursively. Could you implement both?
 */
public class Solution0206_ReverseLinkedList_Approach1 {
    public ListNode reverseList(ListNode head) {
        ListNode node = null;

        while (head != null) {
            ListNode temp = head.next;
            head.next = node;
            node = head;
            head = temp;
        }

        return node;        
    }
}
