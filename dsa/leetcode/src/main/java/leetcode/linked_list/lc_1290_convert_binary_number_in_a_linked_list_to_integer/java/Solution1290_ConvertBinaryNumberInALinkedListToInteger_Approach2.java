package leetcode.linked_list.lc_1290_convert_binary_number_in_a_linked_list_to_integer.java;

// Problem: Convert Binary Number in a Linked List to Integer
// Approach 2/3: ✨Easy Solution💭 || Beginner Friendly✅ || Beats💯% || With Explanation✅ || JAVA/CPP✨
// Source: https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1290 - Convert Binary Number in a Linked List to Integer (Easy)
 *
 * Given head which is a reference node to a singly-linked list. The value of each node in the linked list
 * is either 0 or 1. The linked list holds the binary representation of a number.
 *
 * Return the decimal value of the number in the linked list.
 *
 * The most significant bit is at the head of the linked list.
 *
 * Example 1:
 *
 * Input: head = [1,0,1]
 * Output: 5
 * Explanation: (101) in base 2 = (5) in base 10
 *
 * Example 2:
 *
 * Input: head = [0]
 * Output: 0
 *
 * Constraints:
 *
 * - The Linked List is not empty.
 *
 * - Number of nodes will not exceed 30.
 *
 * - Each node's value is either 0 or 1.
 */
public class Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2 {
    public int getDecimalValue(ListNode head) {
        int count = 1; // Initialize power multiplier
        int num = 0;   // Final decimal value
        ListNode cur = head;

        // First pass: find the length of the list to determine the initial power of 2
        while (cur != null) {
            cur = cur.next;
            count *= 2; // Double count for each node to simulate shifting left
        }

        count /= 2; // Adjust count (it will be one step too far after last iteration)

        cur = head; // Reset pointer to head

        // Second pass: compute decimal value
        while (cur != null) {
            num += cur.val * count; // Add the current bit's decimal contribution
            count /= 2;             // Move to the next lower power of 2
            cur = cur.next;
        }

        return num; // Return the final decimal number
    }
}
