[← Back to Stacks & Queues](../../README.md)

# 🧩 #950 — Reveal Cards In Increasing Order (Python)

## 📖 Problem Statement

You are given an integer array `deck`. There is a deck of cards where every card has a unique integer. The integer on the `i^th` card is `deck[i]`.

You can order the deck in any order you want. Initially, all the cards start face down (unrevealed) in one deck.

You will do the following steps repeatedly until all cards are revealed:

  1. Take the top card of the deck, reveal it, and take it out of the deck.
  2. If there are still cards in the deck then put the next top card of the deck at the bottom of the deck.
  3. If there are still unrevealed cards, go back to step 1. Otherwise, stop.



Return _an ordering of the deck that would reveal the cards in increasing order_.

**Note** that the first entry in the answer is considered to be the top of the deck.

**Example 1:**
    
    
    **Input:** deck = [17,13,11,2,3,5,7]
    **Output:** [2,13,3,11,5,17,7]
    **Explanation:** 
    We get the deck in the order [17,13,11,2,3,5,7] (this order does not matter), and reorder it.
    After reordering, the deck starts as [2,13,3,11,5,17,7], where 2 is the top of the deck.
    We reveal 2, and move 13 to the bottom.  The deck is now [3,11,5,17,7,13].
    We reveal 3, and move 11 to the bottom.  The deck is now [5,17,7,13,11].
    We reveal 5, and move 17 to the bottom.  The deck is now [7,13,11,17].
    We reveal 7, and move 13 to the bottom.  The deck is now [11,17,13].
    We reveal 11, and move 17 to the bottom.  The deck is now [13,17].
    We reveal 13, and move 17 to the bottom.  The deck is now [17].
    We reveal 17.
    Since all the cards revealed are in increasing order, the answer is correct.
    

**Example 2:**
    
    
    **Input:** deck = [1,1000]
    **Output:** [1,1000]
    

**Constraints:**

  * `1 <= deck.length <= 1000`
  * `1 <= deck[i] <= 10^6`
  * All the values of `deck` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0950_RevealCardsInIncreasingOrder_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0950_reveal_cards_in_increasing_order/Solution0950_RevealCardsInIncreasingOrder_Approach1_test.py) · [`Solution0950_RevealCardsInIncreasingOrder_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0950_reveal_cards_in_increasing_order/Solution0950_RevealCardsInIncreasingOrder_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0950_RevealCardsInIncreasingOrder_Approach1.py`](./Solution0950_RevealCardsInIncreasingOrder_Approach1.py)

```python
class Solution0950_RevealCardsInIncreasingOrder_Approach1:
    def deckRevealedIncreasing(self, deck: List[int]) -> List[int]:
        N = len(deck)
        result = [0] * N
        skip = False
        index_in_deck = 0
        index_in_result = 0

        deck.sort()

        while index_in_deck < N:
            # There is an available gap in result
            if result[index_in_result] == 0:

                # Add a card to result
                if not skip:
                    result[index_in_result] = deck[index_in_deck]
                    index_in_deck += 1

                # Toggle skip to alternate between adding and skipping cards
                skip = not skip

            # Progress to the next index of result array
            index_in_result = (index_in_result + 1) % N

        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0950_RevealCardsInIncreasingOrder_Approach2.py`](./Solution0950_RevealCardsInIncreasingOrder_Approach2.py)

```python
class Solution0950_RevealCardsInIncreasingOrder_Approach2:
    def deckRevealedIncreasing(self, deck: List[int]) -> List[int]:
        N = len(deck)
        queue = deque()

        # Create a queue of indexes
        for i in range(N):
            queue.append(i)

        deck.sort()

        # Put cards at correct index in result
        result = [0] * N
        for card in deck:
            # Reveal Card
            result[queue.popleft()] = card

            # Move next card to bottom
            if queue:
                queue.append(queue.popleft())

        return result
```
