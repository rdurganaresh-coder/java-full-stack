package leetcode.linked_list.lc_0445_add_two_numbers_ii.java;

// Problem: Add Two Numbers II
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/add-two-numbers-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #445 - Add Two Numbers II (Medium)
 *
 * You are given two non-empty linked lists representing two non-negative integers. The most significant
 * digit comes first and each of their nodes contains a single digit. Add the two numbers and return the sum
 * as a linked list.
 *
 * You may assume the two numbers do not contain any leading zero, except the number 0 itself.
 *
 * Example 1:
 *
 * Input: l1 = [7,2,4,3], l2 = [5,6,4]
 * Output: [7,8,0,7]
 *
 * Example 2:
 *
 * Input: l1 = [2,4,3], l2 = [5,6,4]
 * Output: [8,0,7]
 *
 * Example 3:
 *
 * Input: l1 = [0], l2 = [0]
 * Output: [0]
 *
 * Constraints:
 *
 * - The number of nodes in each linked list is in the range [1, 100].
 *
 * - 0 <= Node.val <= 9
 *
 * - It is guaranteed that the list represents a number that does not have leading zeros.
 *
 * Follow up: Could you solve it without reversing the input lists?
 */
public class Solution0445_AddTwoNumbersIi_Approach2 {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Stack<Integer> s1 = new Stack<Integer>();
        Stack<Integer> s2 = new Stack<Integer>();
        
        while(l1 != null) {
            s1.push(l1.val);
            l1 = l1.next;
        };
        while(l2 != null) {
            s2.push(l2.val);
            l2 = l2.next;
        }
        
        int totalSum = 0, carry = 0;
        ListNode ans = new ListNode();
        while (!s1.empty() || !s2.empty()) {
            if (!s1.empty()) {
                totalSum += s1.pop();
            }
            if (!s2.empty()) {
                totalSum += s2.pop();
            }
            
            ans.val = totalSum % 10;
            carry = totalSum / 10;
            ListNode head = new ListNode(carry);
            head.next = ans;
            ans = head;
            totalSum = carry;
        }

        return carry == 0 ? ans.next: ans;
    }
}
