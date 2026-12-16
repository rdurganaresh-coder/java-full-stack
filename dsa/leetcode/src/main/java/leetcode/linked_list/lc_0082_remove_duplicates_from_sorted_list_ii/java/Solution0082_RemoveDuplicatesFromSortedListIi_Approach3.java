package leetcode.linked_list.lc_0082_remove_duplicates_from_sorted_list_ii.java;

// Problem: Remove Duplicates from Sorted List II
// Approach 3/3: 🧹 LeetCode 82: Remove Duplicates from Sorted List II (Brute → Optimal) | Cpp | Java | Python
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
public class Solution0082_RemoveDuplicatesFromSortedListIi_Approach3 {
    public ListNode deleteDuplicates(ListNode head) {
        Map<Integer, Integer> freq = new HashMap<>();
        ListNode curr = head;
        while (curr != null) {
            freq.put(curr.val, freq.getOrDefault(curr.val, 0) + 1);
            curr = curr.next;
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        curr = head;
        while (curr != null) {
            if (freq.get(curr.val) == 1) {
                tail.next = new ListNode(curr.val);
                tail = tail.next;
            }
            curr = curr.next;
        }
        return dummy.next;
    }
}
