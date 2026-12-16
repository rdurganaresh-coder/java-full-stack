package leetcode.linked_list.lc_0083_remove_duplicates_from_sorted_list.java;

// Problem: Remove Duplicates from Sorted List
// Approach 1/2: 【Video】Explain important points
// Source: https://leetcode.com/problems/remove-duplicates-from-sorted-list/

import java.util.*;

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
public class Solution0083_RemoveDuplicatesFromSortedList_Approach1 {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode res = head;

        while (head != null && head.next != null) {
            if (head.val == head.next.val) {
                head.next = head.next.next;
            } else {
                head = head.next;
            }
        }

        return res;        
    }
}
