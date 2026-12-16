package leetcode.linked_list.lc_3062_winner_of_the_linked_list_game.java;

// Problem: Winner of the Linked List Game
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/winner-of-the-linked-list-game/

import java.util.*;

public class Solution3062_WinnerOfTheLinkedListGame_Approach1 {
    public String gameResult(ListNode head) {
        ListNode even = head;
        int evenPoints = 0;
        int oddPoints = 0;

        // Traverse through the linked list assigning points
        while (even != null) {
            ListNode odd = even.next;
            if (even.val > odd.val) {
                evenPoints += 1;
            } else {
                oddPoints += 1;
            }
            even = odd.next;
        }

        // Return the winning team
        if (oddPoints > evenPoints) {
            return "Odd";
        } else if (oddPoints < evenPoints) {
            return "Even";
        } else {
            return "Tie";
        }
    }
}
