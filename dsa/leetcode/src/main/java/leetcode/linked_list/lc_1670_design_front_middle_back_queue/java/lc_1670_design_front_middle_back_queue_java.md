<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #1670 — Design Front Middle Back Queue

### *Linked Lists · Array, Linked List, Design, Queue, Doubly-Linked List, Data Stream*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1670** | 🟡 Medium | Array, Linked List, Design, Queue, Doubly-Linked List, Data Stream | [`Solution1670_DesignFrontMiddleBackQueue.java`](./Solution1670_DesignFrontMiddleBackQueue.java) | [Open Problem](https://leetcode.com/problems/design-front-middle-back-queue/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a queue that supports `push` and `pop` operations in the front, middle, and back.

Implement the `FrontMiddleBackQueue` class:

  * `FrontMiddleBackQueue()` Initializes the queue.
  * `void pushFront(int val)` Adds `val` to the **front** of the queue.
  * `void pushMiddle(int val)` Adds `val` to the **middle** of the queue.
  * `void pushBack(int val)` Adds `val` to the **back** of the queue.
  * `int popFront()` Removes the **front** element of the queue and returns it. If the queue is empty, return `-1`.
  * `int popMiddle()` Removes the **middle** element of the queue and returns it. If the queue is empty, return `-1`.
  * `int popBack()` Removes the **back** element of the queue and returns it. If the queue is empty, return `-1`.



**Notice** that when there are **two** middle position choices, the operation is performed on the **frontmost** middle position choice. For example:

  * Pushing `6` into the middle of `[1, 2, 3, 4, 5]` results in `[1, 2, _6_ , 3, 4, 5]`.
  * Popping the middle from `[1, 2, _3_ , 4, 5, 6]` returns `3` and results in `[1, 2, 4, 5, 6]`.



**Example 1:**
    
    
    **Input:**
    ["FrontMiddleBackQueue", "pushFront", "pushBack", "pushMiddle", "pushMiddle", "popFront", "popMiddle", "popMiddle", "popBack", "popFront"]
    [[], [1], [2], [3], [4], [], [], [], [], []]
    **Output:**
    [null, null, null, null, null, 1, 3, 4, 2, -1]
    
    **Explanation:**
    FrontMiddleBackQueue q = new FrontMiddleBackQueue();
    q.pushFront(1);   // [_1_]
    q.pushBack(2);    // [1, _2_]
    q.pushMiddle(3);  // [1, _3_ , 2]
    q.pushMiddle(4);  // [1, _4_ , 3, 2]
    q.popFront();     // return 1 -> [4, 3, 2]
    q.popMiddle();    // return 3 -> [4, 2]
    q.popMiddle();    // return 4 -> [2]
    q.popBack();      // return 2 -> []
    q.popFront();     // return -1 -> [] (The queue is empty)
    

**Constraints:**

  * `1 <= val <= 10^9`
  * At most `1000` calls will be made to `pushFront`, `pushMiddle`, `pushBack`, `popFront`, `popMiddle`, and `popBack`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1670_DesignFrontMiddleBackQueue.java`](./Solution1670_DesignFrontMiddleBackQueue.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The problem seems to require maintaining a queue where elements can be inserted and removed from the front, middle, and back efficiently.

**Approach**

I\'ve implemented a custom queue using a linked list. The `pushFront`, `pushMiddle`, and `pushBack` methods insert elements at the front, middle, and back respectively. Similarly, the `popFront`, `popMiddle`, and `popBack` methods remove elements from the front, middle, and back respectively.

**Complexity**

**This time is only for first Approach**

- Time complexity:
  - `pushFront`: $$O(1)$$
  - `pushMiddle`: $$O(n)$$
  - `pushBack`: $$O(n)$$
  - `popFront`: $$O(1)$$
  - `popMiddle`: $$O(n)$$
  - `popBack`: $$O(n)$$
- Space complexity:
  - $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/design-front-middle-back-queue/solutions/5033124/)_

```java
import java.util.*;

public class Solution1670_DesignFrontMiddleBackQueue {
    class FrontMiddleBackQueue {
    
        public FrontMiddleBackQueue() {
            
        }
        
        public void pushFront(int val) {
            
        }
        
        public void pushMiddle(int val) {
            
        }
        
        public void pushBack(int val) {
            
        }
        
        public int popFront() {
            
        }
        
        public int popMiddle() {
            
        }
        
        public int popBack() {
            
        }
    }
    
    /**
     * Your FrontMiddleBackQueue object will be instantiated and called as such:
     * FrontMiddleBackQueue obj = new FrontMiddleBackQueue();
     * obj.pushFront(val);
     * obj.pushMiddle(val);
     * obj.pushBack(val);
     * int param_4 = obj.popFront();
     * int param_5 = obj.popMiddle();
     * int param_6 = obj.popBack();
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1670_DesignFrontMiddleBackQueueTest.java`](../../../../../../test/java/leetcode/linked_list/lc_1670_design_front_middle_back_queue/java/Solution1670_DesignFrontMiddleBackQueueTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
