[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #846 — Hand of Straights (Python)

## 📖 Problem Statement

Alice has some number of cards and she wants to rearrange the cards into groups so that each group is of size `groupSize`, and consists of `groupSize` consecutive cards.

Given an integer array `hand` where `hand[i]` is the value written on the `i^th` card and an integer `groupSize`, return `true` if she can rearrange the cards, or `false` otherwise.

**Example 1:**
    
    
    **Input:** hand = [1,2,3,6,2,3,4,7,8], groupSize = 3
    **Output:** true
    **Explanation:** Alice's hand can be rearranged as [1,2,3],[2,3,4],[6,7,8]
    

**Example 2:**
    
    
    **Input:** hand = [1,2,3,4,5], groupSize = 4
    **Output:** false
    **Explanation:** Alice's hand can not be rearranged into groups of 4.
    
    

**Constraints:**

  * `1 <= hand.length <= 10^4`
  * `0 <= hand[i] <= 10^9`
  * `1 <= groupSize <= hand.length`



**Note:** This question is the same as 1296: <https://leetcode.com/problems/divide-array-in-sets-of-k-consecutive-numbers/>

---

## 🐍 Python Solutions

**Python tests:** [`Solution0846_HandOfStraights_Approach1_test.py`](../../../../../../test/python/arrays/lc_0846_hand_of_straights/Solution0846_HandOfStraights_Approach1_test.py) · [`Solution0846_HandOfStraights_Approach2_test.py`](../../../../../../test/python/arrays/lc_0846_hand_of_straights/Solution0846_HandOfStraights_Approach2_test.py) · [`Solution0846_HandOfStraights_Approach3_test.py`](../../../../../../test/python/arrays/lc_0846_hand_of_straights/Solution0846_HandOfStraights_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0846_HandOfStraights_Approach1.py`](./Solution0846_HandOfStraights_Approach1.py)

```python
class Solution0846_HandOfStraights_Approach1:
    def isNStraightHand(self, hand: List[int], groupSize: int) -> bool:
        hand_size = len(hand)

        if hand_size % groupSize != 0:
            return False

        # Counter to store the count of each card value
        card_count = Counter(hand)

        # Min-heap to process the cards in sorted order
        min_heap = list(card_count.keys())
        heapq.heapify(min_heap)

        # Process the cards until the heap is empty
        while min_heap:
            current_card = min_heap[0]  # Get the smallest card value
            # Check each consecutive sequence of groupSize cards
            for i in range(groupSize):
                if card_count[current_card + i] == 0:
                    return False
                card_count[current_card + i] -= 1
                if card_count[current_card + i] == 0:
                    if current_card + i != heapq.heappop(min_heap):
                        return False

        return True
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0846_HandOfStraights_Approach2.py`](./Solution0846_HandOfStraights_Approach2.py)

```python
class Solution0846_HandOfStraights_Approach2:
    def isNStraightHand(self, hand: List[int], groupSize: int) -> bool:
        # Map to store the count of each card value
        cardCount = defaultdict(int)
        for card in hand:
            cardCount[card] += 1

        # Sorted list of card values
        sortedCards = sorted(cardCount.keys())
        # Queue to keep track of the number of new groups
        # starting with each card value
        groupStartQueue = deque()
        lastCard = -1
        currentOpenGroups = 0

        for currentCard in sortedCards:
            # Check if there are any discrepancies in the sequence
            # or more groups are required than available cards
            if (
                currentOpenGroups > 0 and currentCard > lastCard + 1
            ) or currentOpenGroups > cardCount[currentCard]:
                return False

            # Calculate the number of new groups starting
            # with the current card
            groupStartQueue.append(cardCount[currentCard] - currentOpenGroups)
            lastCard = currentCard
            currentOpenGroups = cardCount[currentCard]

            # Maintain the queue size to be equal to groupSize
            if len(groupStartQueue) == groupSize:
                currentOpenGroups -= groupStartQueue.popleft()

        # All groups should be completed by the end
        return currentOpenGroups == 0
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0846_HandOfStraights_Approach3.py`](./Solution0846_HandOfStraights_Approach3.py)

```python
class Solution0846_HandOfStraights_Approach3:
    def isNStraightHand(self, hand: List[int], groupSize: int) -> bool:
        if len(hand) % groupSize != 0:
            return False

        # Counter to store the count of each card value
        card_count = Counter(hand)

        for card in hand:
            start_card = card
            # Find the start of the potential straight sequence
            while card_count[start_card - 1]:
                start_card -= 1

            # Process the sequence starting from start_card
            while start_card <= card:
                while card_count[start_card]:
                    # Check if we can form a consecutive sequence
                    # of groupSize cards
                    for next_card in range(start_card, start_card + groupSize):
                        if not card_count[next_card]:
                            return False
                        card_count[next_card] -= 1
                start_card += 1

        return True
```
