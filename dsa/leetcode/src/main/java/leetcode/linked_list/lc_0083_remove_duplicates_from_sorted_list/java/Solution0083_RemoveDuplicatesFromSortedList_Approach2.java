package leetcode.linked_list.lc_0083_remove_duplicates_from_sorted_list.java;

// Problem: Remove Duplicates from Sorted List
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/remove-duplicates-from-sorted-list/

import java.util.*;

//Three pointer approach that we use in in-place reversal of linked list.

/**
 * [PROBLEM STATEMENT]
 * #83 - Remove Duplicates from Sorted List (Easy)
 *
 * Given the head of a sorted linked list, delete all duplicates such that each element appears only once.
 * Return the linked list sorted as well.
 *
 * Example 1:
 *
 * Input: head = [1,1,2]
 * Output: [1,2]
 *
 * Example 2:
 *
 * Input: head = [1,1,2,3,3]
 * Output: [1,2,3]
 *
 * Constraints:
 *
 * - The number of nodes in the list is in the range [0, 300].
 *
 * - -100 <= Node.val <= 100
 *
 * - The list is guaranteed to be sorted in ascending order.
 */
public class Solution0083_RemoveDuplicatesFromSortedList_Approach2 {

    public ListNode deleteDuplicates(ListNode head) {
        ListNode p = null;
        ListNode q = null;
        ListNode r = head;
        while (r != null) {
            if (q != null && q.val == r.val) {
                r = r.next;
                q.next = r;
            } else {
                p = q;
                q = r;
                r = r.next;
            }
        }
        return head;
    }
}
