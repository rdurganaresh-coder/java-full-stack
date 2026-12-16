package leetcode.linked_list.lc_0708_insert_into_a_sorted_circular_linked_list.java;

// Problem: Insert into a Sorted Circular Linked List
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/insert-into-a-sorted-circular-linked-list/

import java.util.*;

public class Solution0708_InsertIntoASortedCircularLinkedList {
    public Node insert(Node head, int insertVal) {
        Node node = new Node(insertVal);
        if (head == null) {
            node.next = node;
            return node;
        }
        Node prev = head, curr = head.next;
        while (curr != head) {
            if ((prev.val <= insertVal && insertVal <= curr.val) 
            || (prev.val > curr.val && (insertVal >= prev.val || insertVal <= curr.val))){
                break;
            }
            prev = curr;
            curr = curr.next;
        }
        prev.next = node;
        node.next = curr;
        return head;
    }
}
