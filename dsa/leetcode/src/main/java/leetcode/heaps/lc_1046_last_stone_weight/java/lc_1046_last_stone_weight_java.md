<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1046 — Last Stone Weight

### *Heaps & Priority Queues · Array, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1046** | 🟢 Easy | Array, Heap (Priority Queue) | [`Solution1046_LastStoneWeight_Approach1.java`](./Solution1046_LastStoneWeight_Approach1.java) · [`Solution1046_LastStoneWeight_Approach2.java`](./Solution1046_LastStoneWeight_Approach2.java) | [Open Problem](https://leetcode.com/problems/last-stone-weight/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `stones` where `stones[i]` is the weight of the `i^th` stone.

We are playing a game with the stones. On each turn, we choose the **heaviest two stones** and smash them together. Suppose the heaviest two stones have weights `x` and `y` with `x <= y`. The result of this smash is:

  * If `x == y`, both stones are destroyed, and
  * If `x != y`, the stone of weight `x` is destroyed, and the stone of weight `y` has new weight `y - x`.



At the end of the game, there is **at most one** stone left.

Return _the weight of the last remaining stone_. If there are no stones left, return `0`.

**Example 1:**
    
    
    **Input:** stones = [2,7,4,1,8,1]
    **Output:** 1
    **Explanation:** 
    We combine 7 and 8 to get 1 so the array converts to [2,4,1,1,1] then,
    we combine 2 and 4 to get 2 so the array converts to [2,1,1,1] then,
    we combine 2 and 1 to get 1 so the array converts to [1,1,1] then,
    we combine 1 and 1 to get 0 so the array converts to [1] then that's the value of the last stone.
    

**Example 2:**
    
    
    **Input:** stones = [1]
    **Output:** 1
    

**Constraints:**

  * `1 <= stones.length <= 30`
  * `1 <= stones[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: ☕ Java & Kotlin Solution | Let's learn when to use Heap (Priority Queue) 🔺 — [`Solution1046_LastStoneWeight_Approach1.java`](./Solution1046_LastStoneWeight_Approach1.java)

#### 📝 Explanation

**Intuition**

As soon as we understand that we need to repeatedly get a maximum/minimum value from an array, we can use Heap (Priority Queue).

You can use Minimum Heap like this:
***PriorityQueue<Integer> minHeap = new PriorityQueue<>();***

Or you can use Maximum Heap this way:
***PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());***

As you can see, if you want to change your heap from min to max you can simply reverse it by adding ***Comparator.reverseOrder()***;

Given this knowledge we can start implementing our solution.

**Approach**

1. Initialize max heap, because we need the biggest stones.
2. Add all stones from our initial array to the heap.
3. While size of our heap is not equal to one we need to remove two stones and confirm if they are equal (then we will add 0 to our heap) or x != y (then we will add y - x to the heap (the biggest stone minus second one)).
4. The last element from the heap will be our answer.

**Complexity**

- Time complexity: $$O(n\text{ }log \text{ } n)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/last-stone-weight/solutions/3222221/)_

```java
import java.util.*;

public class Solution1046_LastStoneWeight_Approach1 {
    public int lastStoneWeight(int[] stones) {
        var maxHeap = new PriorityQueue<Integer>(Comparator.reverseOrder());
        for (int stone : stones) {
            maxHeap.add(stone);
        }
        while (maxHeap.size() != 1) {
            int y = maxHeap.remove();
            int x = maxHeap.remove();
            if (x == y) maxHeap.add(0);
            if (x != y) maxHeap.add(y - x);
        }
        return maxHeap.peek();
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1046_LastStoneWeight_Approach2.java`](./Solution1046_LastStoneWeight_Approach2.java)

```java
import java.util.*;

public class Solution1046_LastStoneWeight_Approach2 {

    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue();
        for (int stone : stones) maxHeap.add(-stone);
        while (maxHeap.size() > 1) {
            int stone1 = maxHeap.remove();
            int stone2 = maxHeap.remove();
            if (stone1 != stone2) maxHeap.add(stone1 - stone2);
        }
        return maxHeap.size() != 0 ? (-maxHeap.remove()) : 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1046_LastStoneWeight_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1046_last_stone_weight/java/Solution1046_LastStoneWeight_Approach1Test.java)
- [`Solution1046_LastStoneWeight_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1046_last_stone_weight/java/Solution1046_LastStoneWeight_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
