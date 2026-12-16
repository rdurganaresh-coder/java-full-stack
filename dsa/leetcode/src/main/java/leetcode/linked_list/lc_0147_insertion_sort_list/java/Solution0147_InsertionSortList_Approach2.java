package leetcode.linked_list.lc_0147_insertion_sort_list.java;

// Problem: Insertion Sort List
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/insertion-sort-list/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #147 - Insertion Sort List (Medium)
 *
 * Given the head of a singly linked list, sort the list using insertion sort, and return the sorted list's head.
 *
 * The steps of the insertion sort algorithm:
 *
 * - Insertion sort iterates, consuming one input element each repetition and growing a sorted output list.
 *
 * - At each iteration, insertion sort removes one element from the input data, finds the location it
 * belongs within the sorted list and inserts it there.
 *
 * - It repeats until no input elements remain.
 *
 * The following is a graphical example of the insertion sort algorithm. The partially sorted list (black)
 * initially contains only the first element in the list. One element (red) is removed from the input data
 * and inserted in-place into the sorted list with each iteration.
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
 * Constraints:
 *
 * - The number of nodes in the list is in the range [1, 5000].
 *
 * - -5000 <= Node.val <= 5000
 */
public class Solution0147_InsertionSortList_Approach2 {
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(0, head);

        ListNode prev = head;
        ListNode cur = head.next;
        while (cur != null) {
            if (prev.val <= cur.val) {
                prev = cur;
                cur = cur.next;
            } else {
                ListNode elem = dummy;
                while (elem.next.val < cur.val) {
                    elem = elem.next;
                }

                prev.next = cur.next;
                cur.next = elem.next;
                elem.next = cur;

                cur = prev.next;
            }
        }

        return dummy.next;
    }
}
