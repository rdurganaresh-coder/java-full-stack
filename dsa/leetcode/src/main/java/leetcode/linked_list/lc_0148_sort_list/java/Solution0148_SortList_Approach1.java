package leetcode.linked_list.lc_0148_sort_list.java;

// Problem: Sort List
// Approach 1/2: ✅ 🔥 8 ms Runtime Beats 99.20% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ ||
// Source: https://leetcode.com/problems/sort-list/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #148 - Sort List (Medium)
 *
 * Given the head of a linked list, return the list after sorting it in ascending order.
 *
 * Example 1:
 *
 * Input: head = [4,2,1,3]
 * Output: [1,2,3,4]
 *
 * Example 2:
 *
 * Input: head = [-1,5,3,4,0]
 * Output: [-1,0,3,4,5]
 *
 * Example 3:
 *
 * Input: head = []
 * Output: []
 *
 * Constraints:
 *
 * - The number of nodes in the list is in the range [0, 5 * 10^4].
 *
 * - -10^5 <= Node.val <= 10^5
 *
 * Follow up: Can you sort the linked list in O(n logn) time and O(1) memory (i.e. constant space)?
 */
public class Solution0148_SortList_Approach1 {
//takesoumen collection 
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) return head;
        
        // Find the middle of the list
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        
        // Split the list
        ListNode mid = slow.next;
        slow.next = null;
        
        ListNode left = sortList(head);
        ListNode right = sortList(mid);
        
        return merge(left, right);
    }
    
    private ListNode merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }
        
        tail.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }
}
