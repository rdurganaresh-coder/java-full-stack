package leetcode.linked_list.lc_0023_merge_k_sorted_lists.java;

// Problem: Merge k Sorted Lists
// Approach 1/3: 【Video】Merge two lists at a time
// Source: https://leetcode.com/problems/merge-k-sorted-lists/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #23 - Merge k Sorted Lists (Hard)
 *
 * You are given an array of k linked-lists lists, each linked-list is sorted in ascending order.
 *
 * Merge all the linked-lists into one sorted linked-list and return it.
 *
 * Example 1:
 *
 * Input: lists = [[1,4,5],[1,3,4],[2,6]]
 * Output: [1,1,2,3,4,4,5,6]
 * Explanation: The linked-lists are:
 * [
 *   1->4->5,
 *   1->3->4,
 *   2->6
 * ]
 * merging them into one sorted linked list:
 * 1->1->2->3->4->4->5->6
 *
 * Example 2:
 *
 * Input: lists = []
 * Output: []
 *
 * Example 3:
 *
 * Input: lists = [[]]
 * Output: []
 *
 * Constraints:
 *
 * - k == lists.length
 *
 * - 0 <= k <= 10^4
 *
 * - 0 <= lists[i].length <= 500
 *
 * - -10^4 <= lists[i][j] <= 10^4
 *
 * - lists[i] is sorted in ascending order.
 *
 * - The sum of lists[i].length will not exceed 10^4.
 */
public class Solution0023_MergeKSortedLists_Approach1 {
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }

        while (lists.length > 1) {
            List<ListNode> temp = new ArrayList<>();
            for (int i = 0; i < lists.length; i += 2) {
                ListNode l1 = lists[i];
                ListNode l2 = i + 1 < lists.length ? lists[i + 1] : null;
                temp.add(mergeLists(l1, l2));
            }
            lists = temp.toArray(new ListNode[0]);
        }

        return lists[0];        
    }

    private ListNode mergeLists(ListNode l1, ListNode l2) {
        ListNode node = new ListNode();
        ListNode ans = node;

        while (l1 != null && l2 != null) {
            if (l1.val > l2.val) {
                node.next = l2;
                l2 = l2.next;
            } else {
                node.next = l1;
                l1 = l1.next;
            }
            node = node.next;
        }

        node.next = l1 != null ? l1 : l2;
        return ans.next;
    }    
}
