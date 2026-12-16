<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2336 — Smallest Number in Infinite Set

### *Heaps & Priority Queues · Hash Table, Design, Heap (Priority Queue), Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2336** | 🟡 Medium | Hash Table, Design, Heap (Priority Queue), Ordered Set | [`Solution2336_SmallestNumberInInfiniteSet.java`](./Solution2336_SmallestNumberInInfiniteSet.java) | [Open Problem](https://leetcode.com/problems/smallest-number-in-infinite-set/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a set which contains all positive integers `[1, 2, 3, 4, 5, ...]`.

Implement the `SmallestInfiniteSet` class:

  * `SmallestInfiniteSet()` Initializes the **SmallestInfiniteSet** object to contain **all** positive integers.
  * `int popSmallest()` **Removes** and returns the smallest integer contained in the infinite set.
  * `void addBack(int num)` **Adds** a positive integer `num` back into the infinite set, if it is **not** already in the infinite set.



**Example 1:**
    
    
    **Input**
    ["SmallestInfiniteSet", "addBack", "popSmallest", "popSmallest", "popSmallest", "addBack", "popSmallest", "popSmallest", "popSmallest"]
    [[], [2], [], [], [], [1], [], [], []]
    **Output**
    [null, null, 1, 2, 3, null, 1, 4, 5]
    
    **Explanation**
    SmallestInfiniteSet smallestInfiniteSet = new SmallestInfiniteSet();
    smallestInfiniteSet.addBack(2);    // 2 is already in the set, so no change is made.
    smallestInfiniteSet.popSmallest(); // return 1, since 1 is the smallest number, and remove it from the set.
    smallestInfiniteSet.popSmallest(); // return 2, and remove it from the set.
    smallestInfiniteSet.popSmallest(); // return 3, and remove it from the set.
    smallestInfiniteSet.addBack(1);    // 1 is added back to the set.
    smallestInfiniteSet.popSmallest(); // return 1, since 1 was added back to the set and
                                       // is the smallest number, and remove it from the set.
    smallestInfiniteSet.popSmallest(); // return 4, and remove it from the set.
    smallestInfiniteSet.popSmallest(); // return 5, and remove it from the set.
    

**Constraints:**

  * `1 <= num <= 1000`
  * At most `1000` calls will be made **in total** to `popSmallest` and `addBack`.

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest answer using Priority Queue (BEATS 100%) 💯💯🔥 | C++ | Java | Python   — [`Solution2336_SmallestNumberInInfiniteSet.java`](./Solution2336_SmallestNumberInInfiniteSet.java)

#### 📝 Explanation

**🧮 Solution Explanation: `SmallestInfiniteSet` Class in C++**

**🧩 Problem Summary**

We are given a **virtual infinite set** containing all positive integers:
**{1, 2, 3, 4, 5, ...}**

We need to implement a class that can do the following operations:

- `popSmallest()`: Removes and returns the **smallest integer** from the set.
- `addBack(num)`: Adds the number `num` **back** into the set **if** it was removed earlier.

---

**🛠️ Implementation Overview**

We implement a class called `SmallestInfiniteSet` using the following data members:

**🔢 `int current`**

- Keeps track of the next smallest number in the infinite sequence.
- Initially set to 1.
- Think of this as the default "next number" unless there’s something smaller in the heap.

**🧺 `priority_queue<int, vector<int>, greater<int>> minHeap`**

- A **min-heap** (priority queue) that stores all the numbers that have been removed (popped) and then **added back**.
- Ensures that we always return the **smallest** added-back number before moving forward with the `current`.

**📦 `unordered_set<int> addedBack`**

- A helper structure to avoid adding duplicates to the heap.
- Keeps track of which numbers have been pushed into the heap so we don’t insert the same number twice.

---

**🧾 Code with Explanation**

**🧪 Example Walkthrough**

**Execution Steps**

addBack(2)
➤ 2 hasn't been popped yet (current = 1), so no effect.

popSmallest()
➤ Returns 1, and sets current = 2

popSmallest()
➤ Returns 2, and sets current = 3

popSmallest()
➤ Returns 3, and sets current = 4

addBack(1)
➤ Adds 1 to minHeap since it was already popped

popSmallest()
➤ Returns 1 from minHeap

popSmallest()
➤ Returns 4, and sets current = 5

popSmallest()
➤ Returns 5, and sets current = 6

**📦 Time & Space Complexity**

| Operation       | Time Complexity                         | Space Complexity |
|----------------|------------------------------------------|------------------|
| `popSmallest()` | O(log k) in worst case (when using heap) | O(k)             |
| `addBack()`     | O(log k)                                 | O(k)             |

> Where `k` is the number of elements in the heap (i.e., added-back numbers).

**✅ Benefits of This Design**

- Efficient even when dealing with a conceptually infinite set.

- Only stores necessary information.

- Guaranteed to return correct results with minimal storage.

_Explanation source: [original post](https://leetcode.com/problems/smallest-number-in-infinite-set/solutions/6618047/)_

```java
import java.util.*;

public class Solution2336_SmallestNumberInInfiniteSet {
    class SmallestInfiniteSet {
        private int current;
        private PriorityQueue<Integer> minHeap;
        private Set<Integer> addedBack;
    
        public SmallestInfiniteSet() {
            current = 1;
            minHeap = new PriorityQueue<>();
            addedBack = new HashSet<>();
        }
    
        public int popSmallest() {
            if (!minHeap.isEmpty()) {
                int smallest = minHeap.poll();
                addedBack.remove(smallest);
                return smallest;
            }
            return current++;
        }
    
        public void addBack(int num) {
            if (num < current && !addedBack.contains(num)) {
                minHeap.offer(num);
                addedBack.add(num);
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2336_SmallestNumberInInfiniteSetTest.java`](../../../../../../test/java/leetcode/heaps/lc_2336_smallest_number_in_infinite_set/java/Solution2336_SmallestNumberInInfiniteSetTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
