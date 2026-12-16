<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #382 — Linked List Random Node

### *Linked Lists · Linked List, Math, Reservoir Sampling, Randomized*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#382** | 🟡 Medium | Linked List, Math, Reservoir Sampling, Randomized | [`Solution0382_LinkedListRandomNode.java`](./Solution0382_LinkedListRandomNode.java) | [Open Problem](https://leetcode.com/problems/linked-list-random-node/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a singly linked list, return a random node's value from the linked list. Each node must have the **same probability** of being chosen.

Implement the `Solution` class:

  * `Solution(ListNode head)` Initializes the object with the head of the singly-linked list `head`.
  * `int getRandom()` Chooses a node randomly from the list and returns its value. All the nodes of the list should be equally likely to be chosen.



**Example 1:**

![](./images/lc_0382_linked_list_random_node_img1.jpg)
    
    
    **Input**
    ["Solution", "getRandom", "getRandom", "getRandom", "getRandom", "getRandom"]
    [[[1, 2, 3]], [], [], [], [], []]
    **Output**
    [null, 1, 3, 2, 2, 3]
    
    **Explanation**
    Solution solution = new Solution([1, 2, 3]);
    solution.getRandom(); // return 1
    solution.getRandom(); // return 3
    solution.getRandom(); // return 2
    solution.getRandom(); // return 2
    solution.getRandom(); // return 3
    // getRandom() should return either 1, 2, or 3 randomly. Each element should have equal probability of returning.
    

**Constraints:**

  * The number of nodes in the linked list will be in the range `[1, 10^4]`.
  * `-10^4 <= Node.val <= 10^4`
  * At most `10^4` calls will be made to `getRandom`.



**Follow up:**

  * What if the linked list is extremely large and its length is unknown to you?
  * Could you solve this efficiently without using extra space?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0382_LinkedListRandomNode.java`](./Solution0382_LinkedListRandomNode.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**3 Solutions:**
* **convert linked list to an array, randomly choose a node from array**
* **Pre-Count the length of linked list, randomly generate an index i, traverse the linked list from head to tail to find out the value of i-th node**
* **Reservoir sampling and K == 1**

**Solution 3: Reservoir sampling and K == 1**
[**Reservoir sampling Wikipedia**](https://en.wikipedia.org/wiki/Reservoir_sampling)

this is a **conditional probability problem**.
* The key point is before we process the N-th element, the probability of each previous N-1 element is equal to each other. **This is very important.**
* so after processing N-th element, the probability of each previous N-1 element is **still equal to each other**.
* At this time, the probability of N-th element is 1/N with no doubt, and the rest `(1 -  1 / N) = (N - 1) / N` will be shared equally by previous `N - 1` elements, that is `(1 - 1 / N) / (N - 1) = K(N - 1) / N / (N - 1) = 1 / N`
* cost O(N) for getRandom every time
* You may wonder since the time complexity is still O(N), why do we have to spend so much.
\t* **In the case of streaming data, we cannot traverse all the data to obtain the length, and then traverse the data again**.

**Python**

**C++**

**Java**

**Solution 1: convert linked list to a list**
* convert linked list to a list, cost O(N) Space and O(N) Time
* Randomly generate an index of list, cost O(1)
* return the value at the random index

**Python**

**C++**

**Java**

**Solution 2: Pre-Count the length of linked list**
* Pre-Count the length of linked list, O(N)
* Randomly generate an index of list, O(N)
* traverse the linked list from head and find the value at the random index

**Python**

**C++**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/linked-list-random-node/solutions/1672358/)_

```java
import java.util.*;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
public class Solution0382_LinkedListRandomNode {

    public Solution0382_LinkedListRandomNode(ListNode head) {
        
    }
    
    public int getRandom() {
        
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution0382_LinkedListRandomNode(head);
 * int param_1 = obj.getRandom();
 */
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0382_LinkedListRandomNodeTest.java`](../../../../../../test/java/leetcode/linked_list/lc_0382_linked_list_random_node/java/Solution0382_LinkedListRandomNodeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
