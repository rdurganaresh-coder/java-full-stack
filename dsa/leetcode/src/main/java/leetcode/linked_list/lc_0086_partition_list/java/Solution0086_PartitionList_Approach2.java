package leetcode.linked_list.lc_0086_partition_list.java;

// Problem: Partition List
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/partition-list/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #86 - Partition List (Medium)
 *
 * Given the head of a linked list and a value x, partition it such that all nodes less than x come before
 * nodes greater than or equal to x.
 *
 * You should preserve the original relative order of the nodes in each of the two partitions.
 *
 * Example 1:
 *
 * Input: head = [1,4,3,2,5,2], x = 3
 * Output: [1,2,2,4,3,5]
 *
 * Example 2:
 *
 * Input: head = [2,1], x = 2
 * Output: [1,2]
 *
 * Constraints:
 *
 * - The number of nodes in the list is in the range [0, 200].
 *
 * - -100 <= Node.val <= 100
 *
 * - -200 <= x <= 200
 */
public class Solution0086_PartitionList_Approach2 {
    public ListNode partition(ListNode head, int x) {
        ListNode head1 = new ListNode(); // will store node.value < x
        ListNode head2 = new ListNode(); // will store node.value >= x

        ListNode tail1 = head1, tail2 = head2, curr = head;

        while (curr != null) {
            if (curr.val < x) {
                tail1.next = curr;
                tail1 = tail1.next;
            } else {
                tail2.next = curr;
                tail2 = tail2.next;
            }
            curr = curr.next;
        }
        // at this point the two lists are not connected the way we want them to
        // we'll need to connect the list with values<x to list with values >= x
        // also the last node (tail2) is currently pointing to some random node but it
        // should point to null
        tail1.next = head2.next;
        tail2.next = null;
        return head1.next;
    }
}
