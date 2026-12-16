package leetcode.linked_list.lc_2074_reverse_nodes_in_even_length_groups.java;

// Problem: Reverse Nodes in Even Length Groups
// Approach 1/2: Beginner Friendly: Simple Slow and Fast Pointer Approach
// Source: https://leetcode.com/problems/reverse-nodes-in-even-length-groups/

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
 * #2074 - Reverse Nodes in Even Length Groups (Medium)
 *
 * You are given the head of a linked list.
 *
 * The nodes in the linked list are sequentially assigned to non-empty groups whose lengths form the
 * sequence of the natural numbers (1, 2, 3, 4, ...). The length of a group is the number of nodes assigned
 * to it. In other words,
 *
 * - The 1^st node is assigned to the first group.
 *
 * - The 2^nd and the 3^rd nodes are assigned to the second group.
 *
 * - The 4^th, 5^th, and 6^th nodes are assigned to the third group, and so on.
 *
 * Note that the length of the last group may be less than or equal to 1 + the length of the second to last
 * group.
 *
 * Reverse the nodes in each group with an even length, and return the head of the modified linked list.
 *
 * Example 1:
 *
 * Input: head = [5,2,6,3,9,1,7,3,8,4]
 * Output: [5,6,2,3,9,1,4,8,3,7]
 * Explanation:
 * - The length of the first group is 1, which is odd, hence no reversal occurs.
 * - The length of the second group is 2, which is even, hence the nodes are reversed.
 * - The length of the third group is 3, which is odd, hence no reversal occurs.
 * - The length of the last group is 4, which is even, hence the nodes are reversed.
 *
 * Example 2:
 *
 * Input: head = [1,1,0,6]
 * Output: [1,0,1,6]
 * Explanation:
 * - The length of the first group is 1. No reversal occurs.
 * - The length of the second group is 2. The nodes are reversed.
 * - The length of the last group is 1. No reversal occurs.
 *
 * Example 3:
 *
 * Input: head = [1,1,0,6,5]
 * Output: [1,0,1,5,6]
 * Explanation:
 * - The length of the first group is 1. No reversal occurs.
 * - The length of the second group is 2. The nodes are reversed.
 * - The length of the last group is 2. The nodes are reversed.
 *
 * Constraints:
 *
 * - The number of nodes in the list is in the range [1, 10^5].
 *
 * - 0 <= Node.val <= 10^5
 */
public class Solution2074_ReverseNodesInEvenLengthGroups_Approach1 {
    public ListNode reverseEvenLengthGroups(ListNode head) {
        ListNode dummy=new ListNode(0,head);
        ListNode slow=dummy;
        ListNode fast=dummy;
        int grp=1;
        while(fast!=null){
            int i=grp;
            while(fast!=null && i>0){
                fast=fast.next;
                i--;
            }
            if(fast==null && slow!=null){
                ListNode reverse_head=slow.next;
                ListNode before_reverse_head=slow;

                int count = 0;
                ListNode temp = reverse_head;
                while (temp != null) {
                    temp = temp.next;
                    count++;
                }
                
                if (count % 2 == 0) {
                    ListNode curr=reverse_head;
                    ListNode nt=null;
                    ListNode prev=null;
                    while(curr!=null){
                        nt=curr.next;
                        curr.next=prev;
                        prev=curr;
                        curr=nt;
                    }
                    before_reverse_head.next=prev;
                    // reverse_head.next = null;
                }
                break;
            }
            if( (slow.next!=fast && fast!=null) && grp%2==0){
                ListNode reverse_head=slow.next;
                ListNode reverse_tail=fast;
                
                ListNode before_reverse_head=slow;
                ListNode after_reverse_tail=fast.next;
                slow.next=null;
                fast.next=null;
                
                // reverse_node(reverse_head,reverse_tail);
                ListNode curr=reverse_head;
                ListNode nt=null;
                ListNode prev=null;
                while(curr!=null){
                    nt=curr.next;
                    curr.next=prev;
                    prev=curr;
                    curr=nt;
                }

                before_reverse_head.next=prev;
                reverse_head.next=after_reverse_tail;
                slow=reverse_head;
                fast=reverse_head;
            }
            else{
                slow=fast;
            }
            
            // fast=fast.next;
            grp++;
        }
        
        return dummy.next;
    }
}
