package leetcode.linked_list.lc_2816_double_a_number_represented_as_a_linked_list.java;

// Problem: Double a Number Represented as a Linked List
// Approach 3/3: Official Editorial #3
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
public class Solution2816_DoubleANumberRepresentedAsALinkedList_Approach3 {
    // To compute twice the value of each node's value and propagate carry
    public int twiceOfVal(ListNode head) {
        // Base case: if head is null, return 0
        if (head == null) return 0;
        
        // Double the value of current node and add the result of next nodes
        int doubledValue = head.val * 2 + twiceOfVal(head.next);
        
        // Update current node's value with the units digit of the result
        head.val = doubledValue % 10;
        
        // Return the carry (tens digit of the result)
        return doubledValue / 10;
    }
    
    public ListNode doubleIt(ListNode head) {
        int carry = twiceOfVal(head);
        
        // If there's a carry, insert a new node at the beginning with the carry value
        if (carry != 0) {
            head = new ListNode(carry, head);
        }
        
        return head;
    }
}
