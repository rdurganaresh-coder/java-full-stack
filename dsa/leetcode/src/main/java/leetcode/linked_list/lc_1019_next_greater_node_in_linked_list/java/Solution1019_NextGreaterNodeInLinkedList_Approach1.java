package leetcode.linked_list.lc_1019_next_greater_node_in_linked_list.java;

// Problem: Next Greater Node In Linked List
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/next-greater-node-in-linked-list/

import java.util.*;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

/**
 * [PROBLEM STATEMENT]
 * #1019 - Next Greater Node In Linked List (Medium)
 *
 * You are given the head of a linked list with n nodes.
 *
 * For each node in the list, find the value of the next greater node. That is, for each node, find the
 * value of the first node that is next to it and has a strictly larger value than it.
 *
 * Return an integer array answer where answer[i] is the value of the next greater node of the i^th node
 * (1-indexed). If the i^th node does not have a next greater node, set answer[i] = 0.
 *
 * Example 1:
 *
 * Input: head = [2,1,5]
 * Output: [5,5,0]
 *
 * Example 2:
 *
 * Input: head = [2,7,4,3,5]
 * Output: [7,0,5,5,0]
 *
 * Constraints:
 *
 * - The number of nodes in the list is n.
 *
 * - 1 <= n <= 10^4
 *
 * - 1 <= Node.val <= 10^9
 */
public class Solution1019_NextGreaterNodeInLinkedList_Approach1 {
    public int[] nextLargerNodes(ListNode head) {
        List<Integer> values = new ArrayList<>();
        while (head != null) {
            values.add(head.val);
            head = head.next;
        }
        
        int n = values.size();
        int[] answer = new int[n];
        Stack<Integer> stack = new Stack<>();
        
        for (int i = 0; i < n; ++i) {
            while (!stack.isEmpty() && values.get(stack.peek()) < values.get(i)) {
                answer[stack.peek()] = values.get(i);
                stack.pop();
            }
            stack.add(i);
        }
        return answer;
    }
}
