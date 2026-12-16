package leetcode.two_pointers.lc_2260_minimum_consecutive_cards_to_pick_up.java;

// Problem: Minimum Consecutive Cards to Pick Up
// Approach 1/2: Beats 96% , solution using concept of sliding window || java
// Source: https://leetcode.com/problems/minimum-consecutive-cards-to-pick-up/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2260 - Minimum Consecutive Cards to Pick Up (Medium)
 *
 * You are given an integer array cards where cards[i] represents the value of the i^th card. A pair of
 * cards are matching if the cards have the same value.
 *
 * Return the minimum number of consecutive cards you have to pick up to have a pair of matching cards among
 * the picked cards. If it is impossible to have matching cards, return -1.
 *
 * Example 1:
 *
 * Input: cards = [3,4,2,3,4,7]
 * Output: 4
 * Explanation: We can pick up the cards [3,4,2,3] which contain a matching pair of cards with value 3. Note
 * that picking up the cards [4,2,3,4] is also optimal.
 *
 * Example 2:
 *
 * Input: cards = [1,0,5,3]
 * Output: -1
 * Explanation: There is no way to pick up a set of consecutive cards that contain a pair of matching cards.
 *
 * Constraints:
 *
 * - 1 <= cards.length <= 10^5
 *
 * - 0 <= cards[i] <= 10^6
 */
public class Solution2260_MinimumConsecutiveCardsToPickUp_Approach1 {
    public int minimumCardPickup(int[] cards) {
        int l=0;
        int r=0;
        int minLen = cards.length+1;
        HashSet<Integer> set = new HashSet<>();
        while(r<cards.length){
            if(set.contains(cards[r])){
                while(cards[l]!= cards[r]){
                    set.remove(cards[l]);
                    l++;
                    
                }

                minLen = Math.min(minLen , r-l+1);
                l++;
            }else{
                set.add(cards[r]);
            }
            r++;
        }
        if(minLen == cards.length+1){
            return -1;
        }else{
            return minLen;
        }

    }
}
