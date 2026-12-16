package leetcode.linked_list.lc_0445_add_two_numbers_ii.java;

// Problem: Add Two Numbers II
// Approach 3/3: ✅ 🔥 0 ms Runtime Beats 100% User confirm 🔥|| Step By Steps Solution ✅ ||  Beginner Friendly  ✅ |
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
public class Solution0445_AddTwoNumbersIi_Approach3 {
 private int getLength(ListNode node) {
  int length = 0;
  while (node != null) {
   length++;
   node = node.next;
  }
  return length;
 }
 private ListNode addLists(ListNode l1, ListNode l2, int[] carry) {
  if (l1 == null) return null;
  ListNode nextNode = addLists(l1.next, l2.next, carry);
  int total = l1.val + l2.val + carry[0];
  carry[0] = total / 10;
  return new ListNode(total % 10, nextNode);
 }
 public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
  int len1 = getLength(l1);
  int len2 = getLength(l2);
  while (len1 < len2) {
   l1 = new ListNode(0, l1);
   len1++;
  }
  while (len2 < len1) {
   l2 = new ListNode(0, l2);
   len2++;
  }
  int[] carry = new int[1];
  ListNode result = addLists(l1, l2, carry);
  if (carry[0] > 0) {
   result = new ListNode(carry[0], result);
  }
  return result;
 }
}
