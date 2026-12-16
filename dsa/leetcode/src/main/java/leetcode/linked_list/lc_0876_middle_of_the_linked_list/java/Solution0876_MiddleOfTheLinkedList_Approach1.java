package leetcode.linked_list.lc_0876_middle_of_the_linked_list.java;

// Problem: Middle of the Linked List
// Approach 1/3: Middle Of The Linked List 🚄 || Beats 100%🔥 || Notes++ || Java, C++, Python
// Source: https://leetcode.com/problems/middle-of-the-linked-list/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #876 - Middle of the Linked List (Easy)
 *
 * Given the head of a singly linked list, return the middle node of the linked list.
 *
 * If there are two middle nodes, return the second middle node.
 *
 * Example 1:
 *
 * Input: head = [1,2,3,4,5]
 * Output: [3,4,5]
 * Explanation: The middle node of the list is node 3.
 *
 * Example 2:
 *
 * Input: head = [1,2,3,4,5,6]
 * Output: [4,5,6]
 * Explanation: Since the list has two middle nodes with values 3 and 4, we return the second one.
 *
 * Constraints:
 *
 * - The number of nodes in the list is in the range [1, 100].
 *
 * - 1 <= Node.val <= 100
 */
public class Solution0876_MiddleOfTheLinkedList_Approach1 {
    public ListNode middleNode(ListNode head) {
        if(head==null || head.next == null) return head;
        ListNode slow=head,fast=head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
