<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #950 — Reveal Cards In Increasing Order

### *Stacks & Queues · Array, Queue, Sorting, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#950** | 🟡 Medium | Array, Queue, Sorting, Simulation | [`Solution0950_RevealCardsInIncreasingOrder_Approach1.java`](./Solution0950_RevealCardsInIncreasingOrder_Approach1.java) · [`Solution0950_RevealCardsInIncreasingOrder_Approach2.java`](./Solution0950_RevealCardsInIncreasingOrder_Approach2.java) · [`Solution0950_RevealCardsInIncreasingOrder_Approach3.java`](./Solution0950_RevealCardsInIncreasingOrder_Approach3.java) | [Open Problem](https://leetcode.com/problems/reveal-cards-in-increasing-order/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0950_RevealCardsInIncreasingOrder_Approach1.java`](./Solution0950_RevealCardsInIncreasingOrder_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share solution to this question with detailed explanation**

**\uD83C\uDFAFProblem Explaination**

- We have an array deck representing a deck of cards.
- We need to simulate the process of revealing cards in increasing order after a certain shuffling of the deck.
**\uD83E\uDDE0Thinking Behind the Solution**

- Sorting the deck first helps us start with the smallest card.
- Using a deque helps in maintaining the positions (indices) in the result array, ensuring that we place the cards in the correct order for revealing.
- The simulation process mimics the process of revealing the cards from the shuffled deck in the desired order.
**\u2705Approach**

**Sort the Deck:**
- Begin by sorting the deck in ascending order. This will help us to start with the smallest card.

**Simulate the Reveal Process:**

- Create a result array of the same size as deck to store the revealed cards in the desired order.
- Use a deque (double-ended queue) to keep track of the indices of the result array. This deque will help in maintaining the order of the cards during the simulation.

**Simulation Process:**

- Start by placing the smallest card (after sorting) at the beginning of the result array (index 0).
- For each card in the sorted deck:
    - Remove the first index from the deque and assign the current card to this index in the result array.
    - Check if there deque is empty, if not:
        - Move the index to the end of the deque.

**Final Result:**

- After processing all cards, the result array will contain the deck in the required order for revealing the cards in increasing order.

**Let\'s walkthrough\uD83D\uDEB6\uD83C\uDFFB\u200D\u2642\uFE0F the implementation process with an example for better understanding\uD83C\uDFAF**

Let\'s use the input `[17, 13, 11, 2, 3, 5, 7]` and go through each step of the simulation to reveal the cards in increasing order.

**Input**

Deck: `[17, 13, 11, 2, 3, 5, 7]`

**Step-by-Step Simulation**

1. **Sort the Deck**:
   - Sorted Deck: `[2, 3, 5, 7, 11, 13, 17]`

2. **Initialize Variables**:
   - `deck`: `[2, 3, 5, 7, 11, 13, 17]`
   - `n` (size of deck): `7`
   - `result`: `[0, 0, 0, 0, 0, 0, 0]` (initialized with zeros)
   - `indices`: `deque([0, 1, 2, 3, 4, 5, 6])`

**Simulation Process**

**1st Card (`2`)**

- `card`: `2`
- `idx` (popped from `indices`): `0`
- `result` after assigning `2` at `idx`: `[2, 0, 0, 0, 0, 0, 0]`
- `indices` after moving `next index: 1` to the end: `deque([2, 3, 4, 5, 6, 1])`

**2nd Card (`3`)**

- `card`: `3`
- `idx` (popped from `indices`): `2`
- `result` after assigning `3` at `idx`: `[2, 0, 3, 0, 0, 0, 0]`
- `indices` after moving `next index: 3` to the end: `deque([4, 5, 6, 1, 3])`

**3rd Card (`5`)**

- `card`: `5`
- `idx` (popped from `indices`): `4`
- `result` after assigning `5` at `idx`: `[2, 0, 3, 0, 5, 0, 0]`
- `indices` after moving `next index: 5` to the end: `deque([6, 1, 3, 5])`

**4th Card (`7`)**

- `card`: `7`
- `idx` (popped from `indices`): `6`
- `result` after assigning `7` at `idx`: `[2, 0, 3, 0, 5, 0, 7]`
- `indices` after moving `3` to the end: `deque([3, 5, 1])`

**5th Card (`11`)**

- `card`: `11`
- `idx` (popped from `indices`): `3`
- `result` after assigning `11` at `idx`: `[2, 0, 3, 11, 5, 0, 7]`
- `indices` after moving `4` to the end: `deque([1, 5])`

**6th Card (`13`)**

- `card`: `13`
- `idx` (popped from `indices`): `1`
- `result` after assigning `13` at `idx`: `[2, 13, 3, 11, 5, 0, 7]`
- `indices` after moving `5` to the end: `deque([5])`

**7th Card (`17`)**

- `card`: `17`
- `idx` (popped from `indices`): `6`
- `result` after assigning `17` at `idx`: `[2, 13, 3, 11, 5, 17, 7]`
- `indices` after moving `6` to the end: `deque([])`

**Final Result**

The `result` array after simulating the process will be `[2, 13, 3, 11, 5, 17, 7]`, which represents the deck of cards revealed in increasing order.

_Explanation source: [original post](https://leetcode.com/problems/reveal-cards-in-increasing-order/solutions/5001469/)_

```java
import java.util.*;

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
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0950_RevealCardsInIncreasingOrder_Approach2.java`](./Solution0950_RevealCardsInIncreasingOrder_Approach2.java)

```java
import java.util.*;

public class Solution0950_RevealCardsInIncreasingOrder_Approach2 {
    public int[] deckRevealedIncreasing(int[] deck) {
        int N = deck.length;
        Queue<Integer> queue = new LinkedList<>();

        // Create a queue of indexes
        for (int i = 0; i < N; i++) {
            queue.add(i);
        }
        
        Arrays.sort(deck);

        // Put cards at correct index in result
        int[] result = new int[N];
        for (int i = 0; i < N; i++) {
            // Reveal Card and place in result
            result[queue.poll()] = deck[i];

            // Move next card to bottom
            queue.add(queue.poll());
        }
        return result;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0950_RevealCardsInIncreasingOrder_Approach3.java`](./Solution0950_RevealCardsInIncreasingOrder_Approach3.java)

```java
import java.util.*;

public class Solution0950_RevealCardsInIncreasingOrder_Approach3 {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        int[] res = new int[deck.length];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < deck.length; i++) {
            q.addLast(i);
        }
        for (int n : deck) {
            int i = q.removeFirst();
            res[i] = n;
            if (!q.isEmpty()) {
                q.addLast(q.removeFirst());
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0950_RevealCardsInIncreasingOrder_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0950_reveal_cards_in_increasing_order/java/Solution0950_RevealCardsInIncreasingOrder_Approach1Test.java)
- [`Solution0950_RevealCardsInIncreasingOrder_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0950_reveal_cards_in_increasing_order/java/Solution0950_RevealCardsInIncreasingOrder_Approach2Test.java)
- [`Solution0950_RevealCardsInIncreasingOrder_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0950_reveal_cards_in_increasing_order/java/Solution0950_RevealCardsInIncreasingOrder_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
