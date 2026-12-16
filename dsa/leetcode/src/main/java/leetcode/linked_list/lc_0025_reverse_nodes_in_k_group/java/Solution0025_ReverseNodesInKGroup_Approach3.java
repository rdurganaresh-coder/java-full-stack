package leetcode.linked_list.lc_0025_reverse_nodes_in_k_group.java;

// Problem: Reverse Nodes in k-Group
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/reverse-nodes-in-k-group/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #25 - Reverse Nodes in k-Group (Hard)
 *
 * Given the head of a linked list, reverse the nodes of the list k at a time, and return the modified list.
 *
 * k is a positive integer and is less than or equal to the length of the linked list. If the number of
 * nodes is not a multiple of k then left-out nodes, in the end, should remain as it is.
 *
 * You may not alter the values in the list's nodes, only nodes themselves may be changed.
 *
 * Example 1:
 *
 * Input: head = [1,2,3,4,5], k = 2
 * Output: [2,1,4,3,5]
 *
 * Example 2:
 *
 * Input: head = [1,2,3,4,5], k = 3
 * Output: [3,2,1,4,5]
 *
 * Constraints:
 *
 * - The number of nodes in the list is n.
 *
 * - 1 <= k <= n <= 5000
 *
 * - 0 <= Node.val <= 1000
 *
 * Follow-up: Can you solve the problem in O(1) extra memory space?
 */
public class Solution0025_ReverseNodesInKGroup_Approach3 {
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
    
    //This recursive approach is super intuitive taken from leetcode discuss.
    
    // Time Complexity: O(n)
    // Extra Space Complexity: O(n)
    
    class Solution1 {
    
        public ListNode reverseKGroup(ListNode head, int k) {
            ListNode cur = head;
            int count = 0;
            while (cur != null && count != k) {
                cur = cur.next;
                count++;
            }
            if (count == k) {
                cur = reverseKGroup(cur, k);
                while (count-- > 0) {
                    ListNode temp = head.next;
                    head.next = cur;
                    cur = head;
                    head = temp;
                }
                head = cur;
            }
            return head;
        }
    }
    
    // An iterative approach
    
    // Time Complexity: O(n)
    // Extra Space Complexity: O(1)
    
    class Solution2 {
    
        public ListNode reverseKGroup(ListNode head, int k) {
            ListNode dummy = new ListNode(0, head);
            ListNode curr = head;
            ListNode prev = dummy;
            ListNode temp = null;
    
            int count = k;
    
            while (curr != null) {
                if (count > 1) {
                    temp = prev.next;
                    prev.next = curr.next;
                    curr.next = curr.next.next;
                    prev.next.next = temp;
    
                    count--;
                } else {
                    prev = curr;
                    curr = curr.next;
    
                    ListNode end = curr;
    
                    for (int i = 0; i < k; ++i) {
                        if (end == null) {
                            return dummy.next;
                        }
                        end = end.next;
                    }
                    count = k;
                }
            }
    
            return dummy.next;
        }
    }
}
