package leetcode.linked_list.lc_3217_delete_nodes_from_linked_list_present_in_array.java;

// Problem: Delete Nodes From Linked List Present in Array
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/delete-nodes-from-linked-list-present-in-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3217 - Delete Nodes From Linked List Present in Array (Medium)
 *
 * You are given an array of integers nums and the head of a linked list. Return the head of the modified
 * linked list after removing all nodes from the linked list that have a value that exists in nums.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3], head = [1,2,3,4,5]
 *
 * Output: [4,5]
 *
 * Explanation:
 *
 * Remove the nodes with values 1, 2, and 3.
 *
 * Example 2:
 *
 * Input: nums = [1], head = [1,2,1,2,1,2]
 *
 * Output: [2,2,2]
 *
 * Explanation:
 *
 * Remove the nodes with value 1.
 *
 * Example 3:
 *
 * Input: nums = [5], head = [1,2,3,4]
 *
 * Output: [1,2,3,4]
 *
 * Explanation:
 *
 * No node has value 5.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 *
 * - All elements in nums are unique.
 *
 * - The number of nodes in the given list is in the range [1, 10^5].
 *
 * - 1 <= Node.val <= 10^5
 *
 * - The input is generated such that there is at least one node in the linked list that has a value not
 * present in nums.
 */
public class Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach1 {

    public ListNode modifiedList(int[] nums, ListNode head) {
        // Create a HashSet for efficient lookup of values in nums
        Set<Integer> valuesToRemove = new HashSet<>();
        for (int num : nums) {
            valuesToRemove.add(num);
        }

        // Handle the case where the head node needs to be removed
        while (head != null && valuesToRemove.contains(head.val)) {
            head = head.next;
        }

        // If the list is empty after removing head nodes, return null
        if (head == null) {
            return null;
        }

        // Iterate through the list, removing nodes with values in the set
        ListNode current = head;
        while (current.next != null) {
            if (valuesToRemove.contains(current.next.val)) {
                // Skip the next node by updating the pointer
                current.next = current.next.next;
            } else {
                // Move to the next node
                current = current.next;
            }
        }

        return head;
    }
}
