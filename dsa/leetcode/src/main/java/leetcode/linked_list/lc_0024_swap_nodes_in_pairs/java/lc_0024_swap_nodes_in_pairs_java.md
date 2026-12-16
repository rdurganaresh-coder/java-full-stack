<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #24 — Swap Nodes in Pairs

### *Linked Lists · Linked List, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#24** | 🟡 Medium | Linked List, Recursion | [`Solution0024_SwapNodesInPairs_Approach1.java`](./Solution0024_SwapNodesInPairs_Approach1.java) · [`Solution0024_SwapNodesInPairs_Approach2.java`](./Solution0024_SwapNodesInPairs_Approach2.java) | [Open Problem](https://leetcode.com/problems/swap-nodes-in-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a linked list, swap every two adjacent nodes and return its head. You must solve the problem without modifying the values in the list's nodes (i.e., only nodes themselves may be changed.)

**Example 1:**

**Input:** head = [1,2,3,4]

**Output:** [2,1,4,3]

**Explanation:**

![](./images/lc_0024_swap_nodes_in_pairs_img1.jpg)

**Example 2:**

**Input:** head = []

**Output:** []

**Example 3:**

**Input:** head = [1]

**Output:** [1]

**Example 4:**

**Input:** head = [1,2,3]

**Output:** [2,1,3]

**Constraints:**

  * The number of nodes in the list is in the range `[0, 100]`.
  * `0 <= Node.val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% 🔥🔥|| Easy Smart Solution 😎|| Notes++ || Java, C++, Python — [`Solution0024_SwapNodesInPairs_Approach1.java`](./Solution0024_SwapNodesInPairs_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Complexity**

**NOTES**

_Explanation source: [original post](https://leetcode.com/problems/swap-nodes-in-pairs/solutions/6527722/)_

```java
import java.util.*;

public class Solution0024_SwapNodesInPairs_Approach1 {
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode temp = head.next;
        head.next = swapPairs(temp.next);
        temp.next = head;
        return temp;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0024_SwapNodesInPairs_Approach2.java`](./Solution0024_SwapNodesInPairs_Approach2.java)

```java
import java.util.*;

//Iterative version
public class Solution0024_SwapNodesInPairs_Approach2 {

    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode temp = dummy;
        while (temp.next != null && temp.next.next != null) {
            ListNode first = temp.next;
            ListNode second = temp.next.next;
            temp.next = second;
            first.next = second.next;
            second.next = first;
            temp = first;
        }
        return dummy.next;
    }
}

//Recursive version
class Solution {

    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode p = head.next;
        head.next = swapPairs(head.next.next);
        p.next = head;
        return p;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0024_SwapNodesInPairs_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0024_swap_nodes_in_pairs/java/Solution0024_SwapNodesInPairs_Approach1Test.java)
- [`Solution0024_SwapNodesInPairs_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0024_swap_nodes_in_pairs/java/Solution0024_SwapNodesInPairs_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
