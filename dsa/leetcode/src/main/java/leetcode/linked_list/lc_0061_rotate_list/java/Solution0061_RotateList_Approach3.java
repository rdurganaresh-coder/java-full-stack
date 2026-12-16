package leetcode.linked_list.lc_0061_rotate_list.java;

// Problem: Rotate List
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/rotate-list/

import java.util.*;

//TC: O(n) + O(n- (n % k)) ~ O(n)
//SC: O(1)

/**
 * [PROBLEM STATEMENT]
 * #61 - Rotate List (Medium)
 *
 * Given the head of a linked list, rotate the list to the right by k places.
 *
 * Example 1:
 *
 * Input: head = [1,2,3,4,5], k = 2
 * Output: [4,5,1,2,3]
 *
 * Example 2:
 *
 * Input: head = [0,1,2], k = 4
 * Output: [2,0,1]
 *
 * Constraints:
 *
 * - The number of nodes in the list is in the range [0, 500].
 *
 * - -100 <= Node.val <= 100
 *
 * - 0 <= k <= 2 * 10^9
 */
public class Solution0061_RotateList_Approach3 {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0)
            return head;

        int l = 1; // length of list
        ListNode temp = head;

        // calculate the list's length
        while (temp.next != null) {
            l++;
            temp = temp.next;
        }

        temp.next = head; // make the list cyclic
        k = k % l; // handles the case where k>l
        k = l - k;

        while (k > 0) {
            temp = temp.next;
            k--;
        }
        head = temp.next;
        temp.next = null;

        return head;
    }
}
