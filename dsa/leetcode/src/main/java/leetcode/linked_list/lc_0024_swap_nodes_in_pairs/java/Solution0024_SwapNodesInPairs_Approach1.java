package leetcode.linked_list.lc_0024_swap_nodes_in_pairs.java;

// Problem: Swap Nodes in Pairs
// Approach 1/2: Beats 100% 🔥🔥|| Easy Smart Solution 😎|| Notes++ || Java, C++, Python
// Source: https://leetcode.com/problems/swap-nodes-in-pairs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #24 - Swap Nodes in Pairs (Medium)
 *
 * Given a linked list, swap every two adjacent nodes and return its head. You must solve the problem
 * without modifying the values in the list's nodes (i.e., only nodes themselves may be changed.)
 *
 * Example 1:
 *
 * Input: head = [1,2,3,4]
 *
 * Output: [2,1,4,3]
 *
 * Explanation:
 *
 * Example 2:
 *
 * Input: head = []
 *
 * Output: []
 *
 * Example 3:
 *
 * Input: head = [1]
 *
 * Output: [1]
 *
 * Example 4:
 *
 * Input: head = [1,2,3]
 *
 * Output: [2,1,3]
 *
 * Constraints:
 *
 * - The number of nodes in the list is in the range [0, 100].
 *
 * - 0 <= Node.val <= 100
 */
public class Solution0024_SwapNodesInPairs_Approach1 {
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode temp = head.next;
        head.next = swapPairs(temp.next);
        temp.next = head;
        return temp;
    }
}
