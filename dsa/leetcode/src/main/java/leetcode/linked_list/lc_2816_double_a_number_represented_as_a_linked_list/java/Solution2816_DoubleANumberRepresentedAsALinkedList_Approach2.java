package leetcode.linked_list.lc_2816_double_a_number_represented_as_a_linked_list.java;

// Problem: Double a Number Represented as a Linked List
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/double-a-number-represented-as-a-linked-list/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2816 - Double a Number Represented as a Linked List (Medium)
 *
 * You are given the head of a non-empty linked list representing a non-negative integer without leading zeroes.
 *
 * Return the head of the linked list after doubling it.
 *
 * Example 1:
 *
 * Input: head = [1,8,9]
 * Output: [3,7,8]
 * Explanation: The figure above corresponds to the given linked list which represents the number 189.
 * Hence, the returned linked list represents the number 189 * 2 = 378.
 *
 * Example 2:
 *
 * Input: head = [9,9,9]
 * Output: [1,9,9,8]
 * Explanation: The figure above corresponds to the given linked list which represents the number 999.
 * Hence, the returned linked list reprersents the number 999 * 2 = 1998.
 *
 * Constraints:
 *
 * - The number of nodes in the list is in the range [1, 10^4]
 *
 * - 0 <= Node.val <= 9
 *
 * - The input is generated such that the list represents a number that does not have leading zeros, except
 * the number 0 itself.
 */
public class Solution2816_DoubleANumberRepresentedAsALinkedList_Approach2 {
    public ListNode doubleIt(ListNode head) {
        // Initialize a stack to store the values of the linked list
        Stack<Integer> values = new Stack<>();
        int val = 0;

        // Traverse the linked list and push its values onto the stack
        while (head != null) {
            values.push(head.val);
            head = head.next;
        }

        ListNode newTail = null;

        // Iterate over the stack of values and the carryover
        while (!values.isEmpty() || val != 0) {
            // Create a new ListNode with value 0 and the previous tail as its next node
            newTail = new ListNode(0, newTail);

            // Calculate the new value for the current node
            // by doubling the last digit, adding carry, and getting the remainder
            if (!values.isEmpty()) {
                val += values.pop() * 2;
            }
            newTail.val = val % 10;
            val /= 10;
        }

        // Return the tail of the new linked list
        return newTail;
    }
}
