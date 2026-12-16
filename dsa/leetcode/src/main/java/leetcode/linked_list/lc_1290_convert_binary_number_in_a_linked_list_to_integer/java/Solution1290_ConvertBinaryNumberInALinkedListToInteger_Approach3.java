package leetcode.linked_list.lc_1290_convert_binary_number_in_a_linked_list_to_integer.java;

// Problem: Convert Binary Number in a Linked List to Integer
// Approach 3/3: In-place reverse and Math - Java, Beats 100% TC & Memory
// Source: https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/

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
public class Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach3 {
    public int getDecimalValue(ListNode head) {
        
        ListNode ith = head, prev = null;
        while(ith!=null){
            ListNode next = ith.next;
            ith.next = prev;
            prev = ith;
            ith = next;
        }

        int res = 0, power = 0;
        while(prev!=null){
            if(prev.val == 1)res+=Math.pow(2,power);
            power++;
            prev = prev.next;
        }

        return res;
    }
}
