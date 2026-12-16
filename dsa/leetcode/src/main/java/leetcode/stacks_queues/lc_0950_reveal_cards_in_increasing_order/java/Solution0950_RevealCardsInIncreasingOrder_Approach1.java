package leetcode.stacks_queues.lc_0950_reveal_cards_in_increasing_order.java;

// Problem: Reveal Cards In Increasing Order
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/reveal-cards-in-increasing-order/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #950 - Reveal Cards In Increasing Order (Medium)
 *
 * You are given an integer array deck. There is a deck of cards where every card has a unique integer. The
 * integer on the i^th card is deck[i].
 *
 * You can order the deck in any order you want. Initially, all the cards start face down (unrevealed) in
 * one deck.
 *
 * You will do the following steps repeatedly until all cards are revealed:
 *
 * - Take the top card of the deck, reveal it, and take it out of the deck.
 *
 * - If there are still cards in the deck then put the next top card of the deck at the bottom of the deck.
 *
 * - If there are still unrevealed cards, go back to step 1. Otherwise, stop.
 *
 * Return an ordering of the deck that would reveal the cards in increasing order.
 *
 * Note that the first entry in the answer is considered to be the top of the deck.
 *
 * Example 1:
 *
 * Input: deck = [17,13,11,2,3,5,7]
 * Output: [2,13,3,11,5,17,7]
 * Explanation:
 * We get the deck in the order [17,13,11,2,3,5,7] (this order does not matter), and reorder it.
 * After reordering, the deck starts as [2,13,3,11,5,17,7], where 2 is the top of the deck.
 * We reveal 2, and move 13 to the bottom.  The deck is now [3,11,5,17,7,13].
 * We reveal 3, and move 11 to the bottom.  The deck is now [5,17,7,13,11].
 * We reveal 5, and move 17 to the bottom.  The deck is now [7,13,11,17].
 * We reveal 7, and move 13 to the bottom.  The deck is now [11,17,13].
 * We reveal 11, and move 17 to the bottom.  The deck is now [13,17].
 * We reveal 13, and move 17 to the bottom.  The deck is now [17].
 * We reveal 17.
 * Since all the cards revealed are in increasing order, the answer is correct.
 *
 * Example 2:
 *
 * Input: deck = [1,1000]
 * Output: [1,1000]
 *
 * Constraints:
 *
 * - 1 <= deck.length <= 1000
 *
 * - 1 <= deck[i] <= 10^6
 *
 * - All the values of deck are unique.
 */
public class Solution0950_RevealCardsInIncreasingOrder_Approach1 {
    public int[] deckRevealedIncreasing(int[] deck) {
        int N = deck.length;
        int[] result = new int[N];
        boolean skip = false;
        int indexInDeck = 0;
        int indexInResult = 0;

        Arrays.sort(deck);

        while (indexInDeck < N) {
            // There is an available gap in result
            if (result[indexInResult] == 0) {

                // Add a card to result
                if (!skip) {
                    result[indexInResult] = deck[indexInDeck];
                    indexInDeck++;
                }

                // Toggle skip to alternate between adding and skipping cards
                skip = !skip;
            }
            // Progress to next index of result array
            indexInResult = (indexInResult + 1) % N;
        }
        return result;
    }
}
