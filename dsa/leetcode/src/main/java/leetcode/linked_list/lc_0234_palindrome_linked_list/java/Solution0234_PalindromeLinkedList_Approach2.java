package leetcode.linked_list.lc_0234_palindrome_linked_list.java;

// Problem: Palindrome Linked List
// Approach 2/3: 【Video】Two Pointers
// Source: https://leetcode.com/problems/palindrome-linked-list/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #234 - Palindrome Linked List (Easy)
 *
 * Given the head of a singly linked list, return true if it is a palindrome or false otherwise.
 *
 * Example 1:
 *
 * Input: head = [1,2,2,1]
 * Output: true
 *
 * Example 2:
 *
 * Input: head = [1,2]
 * Output: false
 *
 * Constraints:
 *
 * - The number of nodes in the list is in the range [1, 10^5].
 *
 * - 0 <= Node.val <= 9
 *
 * Follow up: Could you do it in O(n) time and O(1) space?
 */
public class Solution0234_PalindromeLinkedList_Approach2 {
    public boolean isPalindrome(ListNode head) {
        List<Integer> arr = new ArrayList<>();

        while (head != null) {
            arr.add(head.val);
            head = head.next;
        }

        int left = 0;
        int right = arr.size() - 1;

        while (left < right) {
            if (!arr.get(left).equals(arr.get(right))) {
                return false;
            }
            left++;
            right--;
        }

        return true;        
    }
}
