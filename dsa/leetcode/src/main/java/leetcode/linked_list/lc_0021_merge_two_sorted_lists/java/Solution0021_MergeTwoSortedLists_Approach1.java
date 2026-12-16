package leetcode.linked_list.lc_0021_merge_two_sorted_lists.java;

// Problem: Merge Two Sorted Lists
// Approach 1/2: 【Video】Using dummy pointer and recursion solution as a bonus
// Source: https://leetcode.com/problems/merge-two-sorted-lists/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #21 - Merge Two Sorted Lists (Easy)
 *
 * You are given the heads of two sorted linked lists list1 and list2.
 *
 * Merge the two lists into one sorted list. The merged list must contain all the original nodes, with their
 * links rearranged so that the values are in non-decreasing order.
 *
 * Return the head of the merged linked list.
 *
 * Example 1:
 *
 * Input: list1 = [1,2,4], list2 = [1,3,4]
 * Output: [1,1,2,3,4,4]
 *
 * Example 2:
 *
 * Input: list1 = [], list2 = []
 * Output: []
 *
 * Example 3:
 *
 * Input: list1 = [], list2 = [0]
 * Output: [0]
 *
 * Constraints:
 *
 * - The number of nodes in both lists is in the range [0, 50].
 *
 * - -100 <= Node.val <= 100
 *
 * - Both list1 and list2 are sorted in non-decreasing order.
 */
public class Solution0021_MergeTwoSortedLists_Approach1 {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode();
        ListNode cur = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val > list2.val) {
                cur.next = list2;
                list2 = list2.next;
            } else {
                cur.next = list1;
                list1 = list1.next;
            }
            cur = cur.next;
        }

        cur.next = (list1 != null) ? list1 : list2;

        return dummy.next;        
    }
}
