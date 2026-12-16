package leetcode.linked_list.lc_3063_linked_list_frequency.java;

// Problem: Linked List Frequency
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/linked-list-frequency/

import java.util.*;

public class Solution3063_LinkedListFrequency_Approach1 {
    public ListNode frequenciesOfElements(ListNode head) {
        int maxValue = 100000; // Maximum element value 
        int[] frequencies = new int[maxValue];
        ListNode current = head;

        // Find the frequency of each element
        while (current != null) {
            frequencies[current.val - 1]++;
            current = current.next;
        }

        ListNode freqHead = new ListNode(0);
        current = freqHead;

        // Create a linked list of the frequencies of the elements
        for (int i = 0; i < maxValue; i++) {
            if (frequencies[i] > 0) {
                current.next = new ListNode(frequencies[i]);
                current = current.next;
            }
        }
        return freqHead.next;
    }
}
