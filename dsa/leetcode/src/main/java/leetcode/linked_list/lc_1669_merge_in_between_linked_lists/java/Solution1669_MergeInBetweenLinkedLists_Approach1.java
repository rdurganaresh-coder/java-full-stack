package leetcode.linked_list.lc_1669_merge_in_between_linked_lists.java;

// Problem: Merge In Between Linked Lists
// Approach 1/3: Official Editorial #1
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
public class Solution1669_MergeInBetweenLinkedLists_Approach1 {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        List<Integer> mergeArray = new ArrayList<>();
        
        // Add list1 node values before `a` to the array.
        int index = 0;
        ListNode current1 = list1;
        while (index < a) {
            mergeArray.add(current1.val);
            current1 = current1.next;
            index++;
        }

        // Add list2 node values to the array
        ListNode current2 = list2;
        while (current2 != null) {
            mergeArray.add(current2.val);
            current2 = current2.next;
        }

        // Find node b + 1
        while (index < b + 1) {
            current1 = current1.next;
            index++;
        }

        // Add list1 node values after `b` to the array.
        while (current1 != null) {
            mergeArray.add(current1.val);
            current1 = current1.next;
        }

        // Build a linked list with the result by iterating over the array
        // in reverse order and inserting new nodes to the front of the list
        ListNode resultList = null;
        for (int i = mergeArray.size() - 1; i >= 0; i--) {
            ListNode newNode = new ListNode(mergeArray.get(i), resultList);
            resultList = newNode;
        }
        return resultList;
    }
}
