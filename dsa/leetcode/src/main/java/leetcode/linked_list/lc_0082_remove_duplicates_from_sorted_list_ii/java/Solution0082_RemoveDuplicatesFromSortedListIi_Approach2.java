package leetcode.linked_list.lc_0082_remove_duplicates_from_sorted_list_ii.java;

// Problem: Remove Duplicates from Sorted List II
// Approach 2/3: simple solution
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
public class Solution0082_RemoveDuplicatesFromSortedListIi_Approach2 {
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null||head.next==null)
        return head;
        ListNode prev = new ListNode(-1);
        ListNode dummy = prev;
        dummy.next=head;
        ListNode curr = head;
        while(curr!=null&&curr.next!=null)
        {
            if(curr.val==curr.next.val)
            {
                while(curr.next!=null&&curr.val==curr.next.val)
                {
                    curr=curr.next;
                }
                dummy.next=curr.next;
            }
            else
            {
                dummy=dummy.next;
            }
            curr=curr.next;
        }
        return prev.next;
    }
}
