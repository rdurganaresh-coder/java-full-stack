package leetcode.linked_list.lc_0206_reverse_linked_list.java;

// Problem: Reverse Linked List
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/reverse-linked-list/

import java.util.*;

//Use three pointers and so you can change the next of the mid to the first one without losing the track of the original left.
//Iterative version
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
public class Solution0206_ReverseLinkedList_Approach3 {

    public ListNode reverseList(ListNode head) {
        ListNode current = head;
        ListNode previous = null;
        ListNode nextCurrent = null;
    
        while (current != null) {
            nextCurrent = current.next;
            current.next = previous;
            previous = current;
            current = nextCurrent;
        }

        return previous;
    }
}

//Recursive version
class Solution {

    public ListNode reverseList(ListNode head) {
        return rev(head, null);
    }

    public ListNode rev(ListNode node, ListNode pre) {
        if (node == null) return pre;
        ListNode temp = node.next;
        node.next = pre;
        return rev(temp, node);
    }
}
