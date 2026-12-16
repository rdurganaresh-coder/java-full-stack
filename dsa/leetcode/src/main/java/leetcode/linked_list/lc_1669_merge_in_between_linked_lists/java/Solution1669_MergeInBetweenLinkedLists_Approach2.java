package leetcode.linked_list.lc_1669_merge_in_between_linked_lists.java;

// Problem: Merge In Between Linked Lists
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/merge-in-between-linked-lists/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1669 - Merge In Between Linked Lists (Medium)
 *
 * You are given two linked lists: list1 and list2 of sizes n and m respectively.
 *
 * Remove list1's nodes from the a^th node to the b^th node, and put list2 in their place.
 *
 * The blue edges and nodes in the following figure indicate the result:
 *
 * Build the result list and return its head.
 *
 * Example 1:
 *
 * Input: list1 = [10,1,13,6,9,5], a = 3, b = 4, list2 = [1000000,1000001,1000002]
 * Output: [10,1,13,1000000,1000001,1000002,5]
 * Explanation: We remove the nodes 3 and 4 and put the entire list2 in their place. The blue edges and
 * nodes in the above figure indicate the result.
 *
 * Example 2:
 *
 * Input: list1 = [0,1,2,3,4,5,6], a = 2, b = 5, list2 = [1000000,1000001,1000002,1000003,1000004]
 * Output: [0,1,1000000,1000001,1000002,1000003,1000004,6]
 * Explanation: The blue edges and nodes in the above figure indicate the result.
 *
 * Constraints:
 *
 * - 3 <= list1.length <= 10^4
 *
 * - 1 <= a <= b < list1.length - 1
 *
 * - 1 <= list2.length <= 10^4
 */
public class Solution1669_MergeInBetweenLinkedLists_Approach2 {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode start = null;
        ListNode end = list1;

        // Set start to node a - 1 and end to node b
        for (int index = 0; index < b; index++) {
            if (index == a - 1) {
                start = end;
            }
            end = end.next;
        }
        // Connect the start node to list2
        start.next = list2;

        // Find the tail of list2
        while (list2.next != null) {
            list2 = list2.next;
        }
        // Set the tail of list2 to end.next
        list2.next = end.next;
        end.next = null;
        
        return list1;
    }
}
