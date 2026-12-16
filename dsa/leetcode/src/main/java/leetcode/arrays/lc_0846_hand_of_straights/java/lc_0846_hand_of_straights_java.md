<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #846 — Hand of Straights

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#846** | 🟡 Medium | Array, Hash Table, Greedy, Sorting | [`Solution0846_HandOfStraights_Approach1.java`](./Solution0846_HandOfStraights_Approach1.java) · [`Solution0846_HandOfStraights_Approach2.java`](./Solution0846_HandOfStraights_Approach2.java) · [`Solution0846_HandOfStraights_Approach3.java`](./Solution0846_HandOfStraights_Approach3.java) | [Open Problem](https://leetcode.com/problems/hand-of-straights/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0846_HandOfStraights_Approach1.java`](./Solution0846_HandOfStraights_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem is about arranging cards into groups of consecutive sequences. The key observation is that, to form valid groups, each smallest number in the group should lead to `groupSize - 1` consecutive numbers following it. If we can always find such sequences starting from the smallest number, then it is possible to arrange the cards into the desired groups.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Sort the Cards**: The first step is to sort the cards. Sorting helps us to easily identify and form consecutive sequences.

2. **Find Successors**: For each number in the sorted array, if it hasn\'t already been used in a group (indicated by a value of -1), try to form a group starting with that number. Use a helper function `findSuccessors` to check if it is possible to form a valid group starting from the current number.

3. **Mark Used Cards**: Once a card is used in a group, mark it as -1 to indicate it has been processed.

4. **Check Group Formation**: For each number, use the helper function to see if a group of `groupSize` consecutive numbers can be formed. If at any point, it is not possible to form such a group, return false.

5. **Completion Check**: If all numbers can be grouped correctly, return true.

**Complexity**

- **Time Complexity**: Sorting the array takes \\(O(n \\log n)\\). The subsequent grouping operation in the worst case can take \\(O(n \\times groupSize)\\), leading to an overall time complexity of \\(O(n \\log n + n \\times groupSize)\\).
- **Space Complexity**: The space complexity is \\(O(1)\\) for the in-place operations (aside from the input array).

**Approach Summary**

| Step            | Action                                                         | State of `hand` (example)                 |
|-----------------|----------------------------------------------------------------|------------------------------------------|
| 1. Sort         | Sort the array `hand`                                          | `[1, 2, 2, 3, 3, 4, 6, 7, 8]`            |
| 2. Group Check  | Start from the smallest element and try to form a group        | Current element: `1`                     |
| 3. Find Group   | Try to find `groupSize` consecutive elements starting from `1` | Group found: `[1, 2, 3]`                 |
| 4. Mark Used    | Mark elements used in the group as `-1`                        | `[-1, -1, 2, -1, 3, 4, 6, 7, 8]`         |
| 5. Repeat       | Move to the next unused element and repeat the process         | Current element: `2`, Group found: `[2, 3, 4]` |
| 6. Final Check  | Continue until all elements are processed                      | All groups formed successfully           |
| 7. Result       | If all elements are grouped correctly, return `true`           | `true`                                   |

**Step by Step Example Explanation**

**Input**: `hand = [1, 2, 3, 6, 2, 3, 4, 7, 8]`, `groupSize = 3`
**Output**: `true`
**Explanation**: Alice\'s hand can be rearranged as `[1, 2, 3]`, `[2, 3, 4]`, `[6, 7, 8]`.

**Steps**

1. **Sort the Array**:
   - Sort the array to facilitate forming consecutive groups.
   - **Example**: After sorting, `hand = [1, 2, 2, 3, 3, 4, 6, 7, 8]`.

2. **Iterate Through the Sorted Array**:
   - Use a helper function to try and form a group starting from the current element if it hasn\'t been used already.

3. **Helper Function**:
   - This function attempts to form a group of `groupSize` consecutive numbers.
   - Mark elements that are used by setting them to `-1`.

**Detailed Explanation Using Tables**

**Step 1: Sort the Array**

| Initial `hand`       | Sorted `hand`            |
|----------------------|--------------------------|
| `[1, 2, 3, 6, 2, 3, 4, 7, 8]` | `[1, 2, 2, 3, 3, 4, 6, 7, 8]` |

**Step 2: Iterate Through the Sorted Array**

| Index `i` | Current Element | Action                              | Updated `hand`                        |
|-----------|------------------|-------------------------------------|---------------------------------------|
| 0         | 1                | Form group `[1, 2, 3]`              | `[-1, -1, 2, -1, 3, 4, 6, 7, 8]`      |
| 1         | 2 (already used) | Skip                                | `[-1, -1, 2, -1, 3, 4, 6, 7, 8]`      |
| 2         | 2                | Form group `[2, 3, 4]`              | `[-1, -1, -1, -1, -1, -1, 6, 7, 8]`   |
| 3         | 3 (already used) | Skip                                | `[-1, -1, -1, -1, -1, -1, 6, 7, 8]`   |
| 4         | 3 (already used) | Skip                                | `[-1, -1, -1, -1, -1, -1, 6, 7, 8]`   |
| 5         | 4 (already used) | Skip                                | `[-1, -1, -1, -1, -1, -1, 6, 7, 8]`   |
| 6         | 6                | Form group `[6, 7, 8]`              | `[-1, -1, -1, -1, -1, -1, -1, -1, -1]`|
| 7         | 7 (already used) | Skip                                | `[-1, -1, -1, -1, -1, -1, -1, -1, -1]`|
| 8         | 8 (already used) | Skip                                | `[-1, -1, -1, -1, -1, -1, -1, -1, -1]`|

**Final Check**

All elements have been grouped successfully. Hence, return `true`.

_Explanation source: [original post](https://leetcode.com/problems/hand-of-straights/solutions/5266460/)_

```java
import java.util.*;

public class Solution0846_HandOfStraights_Approach1 {

    public boolean isNStraightHand(int[] hand, int groupSize) {
        int handSize = hand.length;
        if (handSize % groupSize != 0) {
            return false;
        }

        // TreeMap to store the count of each card value
        Map<Integer, Integer> cardCount = new TreeMap<>();
        for (int i = 0; i < handSize; i++) {
            cardCount.put(hand[i], cardCount.getOrDefault(hand[i], 0) + 1);
        }

        // Process the cards until the map is empty
        while (cardCount.size() > 0) {
            // Get the smallest card value
            int current_card = cardCount.entrySet().iterator().next().getKey();
            // Check each consecutive sequence of groupSize cards
            for (int i = 0; i < groupSize; i++) {
                // If a card is missing or has exhausted its occurrences
                if (!cardCount.containsKey(current_card + i)) return false;
                cardCount.put(
                    current_card + i,
                    cardCount.get(current_card + i) - 1
                );
                // Remove the card value if its occurrences are exhausted
                if (cardCount.get(current_card + i) == 0) cardCount.remove(
                    current_card + i
                );
            }
        }

        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0846_HandOfStraights_Approach2.java`](./Solution0846_HandOfStraights_Approach2.java)

```java
import java.util.*;

public class Solution0846_HandOfStraights_Approach2 {

    public boolean isNStraightHand(int[] hand, int groupSize) {
        // Map to store the count of each card value
        Map<Integer, Integer> cardCount = new TreeMap<>();

        for (int card : hand) {
            cardCount.put(card, cardCount.getOrDefault(card, 0) + 1);
        }

        // Queue to keep track of the number of new groups
        // starting with each card value
        Queue<Integer> groupStartQueue = new LinkedList<>();
        int lastCard = -1,
            currentOpenGroups = 0;
        for (Map.Entry<Integer, Integer> entry : cardCount.entrySet()) {
            int currentCard = entry.getKey();
            // Check if there are any discrepancies in the sequence
            // or more groups are required than available cards
            if (
                (currentOpenGroups > 0 && currentCard > lastCard + 1) ||
                currentOpenGroups > cardCount.get(currentCard)
            ) {
                return false;
            }
            // Calculate the number of new groups starting with the current card
            groupStartQueue.offer(
                cardCount.get(currentCard) - currentOpenGroups
            );
            lastCard = currentCard;
            currentOpenGroups = cardCount.get(currentCard);
            // Maintain the queue size to be equal to groupSize
            if (groupStartQueue.size() == groupSize) {
                currentOpenGroups -= groupStartQueue.poll();
            }
        }

        // All groups should be completed by the end
        return currentOpenGroups == 0;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0846_HandOfStraights_Approach3.java`](./Solution0846_HandOfStraights_Approach3.java)

```java
import java.util.*;

public class Solution0846_HandOfStraights_Approach3 {

    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }

        // HashMap to store the count of each card value
        HashMap<Integer, Integer> cardCount = new HashMap<>();
        for (int card : hand) {
            int count = cardCount.getOrDefault(card, 0);
            cardCount.put(card, count + 1);
        }

        for (int card : hand) {
            int startCard = card;
            // Find the start of the potential straight sequence
            while (cardCount.getOrDefault(startCard - 1, 0) > 0) {
                startCard--;
            }

            // Process the sequence starting from startCard
            while (startCard <= card) {
                while (cardCount.getOrDefault(startCard, 0) > 0) {
                    // Check if we can form a consecutive sequence
                    // of groupSize cards
                    for (
                        int nextCard = startCard;
                        nextCard < startCard + groupSize;
                        nextCard++
                    ) {
                        if (cardCount.getOrDefault(nextCard, 0) == 0) {
                            return false;
                        }
                        cardCount.put(nextCard, cardCount.get(nextCard) - 1);
                    }
                }
                startCard++;
            }
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0846_HandOfStraights_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0846_hand_of_straights/java/Solution0846_HandOfStraights_Approach1Test.java)
- [`Solution0846_HandOfStraights_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0846_hand_of_straights/java/Solution0846_HandOfStraights_Approach2Test.java)
- [`Solution0846_HandOfStraights_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0846_hand_of_straights/java/Solution0846_HandOfStraights_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
