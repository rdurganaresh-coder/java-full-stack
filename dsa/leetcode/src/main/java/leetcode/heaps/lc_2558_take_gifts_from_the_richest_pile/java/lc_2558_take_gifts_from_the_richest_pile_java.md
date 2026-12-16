<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2558 — Take Gifts From the Richest Pile

### *Heaps & Priority Queues · Array, Heap (Priority Queue), Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2558** | 🟢 Easy | Array, Heap (Priority Queue), Simulation | [`Solution2558_TakeGiftsFromTheRichestPile_Approach1.java`](./Solution2558_TakeGiftsFromTheRichestPile_Approach1.java) · [`Solution2558_TakeGiftsFromTheRichestPile_Approach2.java`](./Solution2558_TakeGiftsFromTheRichestPile_Approach2.java) · [`Solution2558_TakeGiftsFromTheRichestPile_Approach3.java`](./Solution2558_TakeGiftsFromTheRichestPile_Approach3.java) | [Open Problem](https://leetcode.com/problems/take-gifts-from-the-richest-pile/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `gifts` denoting the number of gifts in various piles. Every second, you do the following:

  * Choose the pile with the maximum number of gifts.
  * If there is more than one pile with the maximum number of gifts, choose any.
  * Reduce the number of gifts in the pile to the floor of the square root of the original number of gifts in the pile.



Return _the number of gifts remaining after_`k` _seconds._

**Example 1:**
    
    
    **Input:** gifts = [25,64,9,4,100], k = 4
    **Output:** 29
    **Explanation:** 
    The gifts are taken in the following way:
    - In the first second, the last pile is chosen and 10 gifts are left behind.
    - Then the second pile is chosen and 8 gifts are left behind.
    - After that the first pile is chosen and 5 gifts are left behind.
    - Finally, the last pile is chosen again and 3 gifts are left behind.
    The final remaining gifts are [5,8,9,4,3], so the total number of gifts remaining is 29.
    

**Example 2:**
    
    
    **Input:** gifts = [1,1,1,1], k = 4
    **Output:** 4
    **Explanation:** 
    In this case, regardless which pile you choose, you have to leave behind 1 gift in each pile. 
    That is, you can't take any pile with you. 
    So, the total gifts remaining are 4.
    

**Constraints:**

  * `1 <= gifts.length <= 10^3`
  * `1 <= gifts[i] <= 10^9`
  * `1 <= k <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2558_TakeGiftsFromTheRichestPile_Approach1.java`](./Solution2558_TakeGiftsFromTheRichestPile_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(nlogn)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/take-gifts-from-the-richest-pile/solutions/3143788/)_

```java
import java.util.*;

public class Solution2558_TakeGiftsFromTheRichestPile_Approach1 {

    public long pickGifts(int[] gifts, int k) {
        int n = gifts.length;

        // Perform the operation k times
        for (int i = 0; i < k; i++) {
            // Initialize the index of the richest pile (maximum element)
            int richestPileIndex = 0;

            // Iterate through the array to find the index of the maximum element
            for (
                int currentPileIndex = 0;
                currentPileIndex < n;
                currentPileIndex++
            ) {
                // If we find a new maximum, update the index
                if (gifts[richestPileIndex] < gifts[currentPileIndex]) {
                    richestPileIndex = currentPileIndex;
                }
            }

            // Replace the richest pile with the floor of its square root
            gifts[richestPileIndex] = (int) Math.floor(
                Math.sqrt(gifts[richestPileIndex])
            );
        }

        // Calculate the sum of the remaining gifts in the array
        long numberOfRemainingGifts = Arrays.stream(gifts)
            .mapToLong(gift -> gift) // Map to long to avoid overflow
            .sum();

        return numberOfRemainingGifts;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2558_TakeGiftsFromTheRichestPile_Approach2.java`](./Solution2558_TakeGiftsFromTheRichestPile_Approach2.java)

```java
import java.util.*;

public class Solution2558_TakeGiftsFromTheRichestPile_Approach2 {

    public long pickGifts(int[] gifts, int k) {
        int n = gifts.length;

        // Create a list from the gifts array and sort it
        List<Integer> sortedGifts = new ArrayList<>();
        for (int gift : gifts) {
            sortedGifts.add(gift);
        }
        Collections.sort(sortedGifts);

        // Perform the operation k times
        for (int i = 0; i < k; i++) {
            // Get the largest element (last element in the sorted list)
            int maxElement = sortedGifts.get(n - 1);
            sortedGifts.remove(n - 1);

            // Calculate the square root of the max element
            int sqrtElement = (int) Math.floor(Math.sqrt(maxElement));

            // Find the index where the square root should be inserted
            int spotOfSqrt = Collections.binarySearch(sortedGifts, sqrtElement);

            // If the value isn't found, binarySearch returns a negative index
            if (spotOfSqrt < 0) {
                spotOfSqrt = -(spotOfSqrt + 1);
            }

            sortedGifts.add(spotOfSqrt, sqrtElement); // Insert the square root at the correct index
        }

        // Calculate the sum of the remaining gifts in the array
        long numberOfRemainingGifts = 0;
        for (int gift : sortedGifts) {
            numberOfRemainingGifts += gift;
        }

        return numberOfRemainingGifts;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2558_TakeGiftsFromTheRichestPile_Approach3.java`](./Solution2558_TakeGiftsFromTheRichestPile_Approach3.java)

```java
import java.util.*;

public class Solution2558_TakeGiftsFromTheRichestPile_Approach3 {

    public long pickGifts(int[] gifts, int k) {
        // Convert int[] to List<Integer> manually for efficient initialization of the heap
        // Negate values to simulate max-heap
        List<Integer> giftsList = new ArrayList<>();
        for (int gift : gifts) {
            giftsList.add(-gift);
        }

        // Initialize giftsHeap from giftsList
        PriorityQueue<Integer> giftsHeap = new PriorityQueue<>(giftsList);
        // Perform the operation 'k' times
        for (int i = 0; i < k; i++) {
            // Get the maximum element from the heap (top element)
            int maxElement = -giftsHeap.poll();

            // Insert the floor of the square root of the maximum element back into the heap
            giftsHeap.offer(-(int) Math.sqrt(maxElement));
        }

        // Accumulate the sum of the elements in the heap
        long numberOfRemainingGifts = 0;
        while (!giftsHeap.isEmpty()) {
            numberOfRemainingGifts -= giftsHeap.poll();
        }

        return numberOfRemainingGifts;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2558_TakeGiftsFromTheRichestPile_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2558_take_gifts_from_the_richest_pile/java/Solution2558_TakeGiftsFromTheRichestPile_Approach1Test.java)
- [`Solution2558_TakeGiftsFromTheRichestPile_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2558_take_gifts_from_the_richest_pile/java/Solution2558_TakeGiftsFromTheRichestPile_Approach2Test.java)
- [`Solution2558_TakeGiftsFromTheRichestPile_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2558_take_gifts_from_the_richest_pile/java/Solution2558_TakeGiftsFromTheRichestPile_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
