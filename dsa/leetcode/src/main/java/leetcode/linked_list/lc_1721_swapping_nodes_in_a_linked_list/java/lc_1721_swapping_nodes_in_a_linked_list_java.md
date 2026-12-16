<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #1721 — Swapping Nodes in a Linked List

### *Linked Lists · Linked List, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1721** | 🟡 Medium | Linked List, Two Pointers | [`Solution1721_SwappingNodesInALinkedList.java`](./Solution1721_SwappingNodesInALinkedList.java) | [Open Problem](https://leetcode.com/problems/swapping-nodes-in-a-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `head` of a linked list, and an integer `k`.

Return _the head of the linked list after**swapping** the values of the _`k^th` _node from the beginning and the_`k^th` _node from the end (the list is**1-indexed**)._

**Example 1:**

![](./images/lc_1721_swapping_nodes_in_a_linked_list_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5], k = 2
    **Output:** [1,4,3,2,5]
    

**Example 2:**
    
    
    **Input:** head = [7,9,6,6,7,8,3,0,9,5], k = 5
    **Output:** [7,9,6,6,8,7,3,0,9,5]
    

**Constraints:**

  * The number of nodes in the list is `n`.
  * `1 <= k <= n <= 10^5`
  * `0 <= Node.val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1721_SwappingNodesInALinkedList.java`](./Solution1721_SwappingNodesInALinkedList.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

Our main task is to **determine the locations of the nodes** whose values are to be swapped. This can be done by traversing the list using two pointers - *fast* and *slow*, with a certain distance between them. The pointers move one node at a time. The distance should be chosen such that:
- when *slow* is at *head*, *fast* points at the first node for swapping
- when *fast* is at the end, *slow* points at the second node for swapping

**Example**

Let\'s take this example:

It\'s easy to see that we have to swap *2* and *4*. Let\'s implement that.

We traverse this list with *fast* and *slow*.

It is convenient to choose the initial position for *slow* to be at *head*, e.g. *1*. If we choose *fast* to be *k* nodes after *slow* - at *3* - we miss the node *2*. Therefore, we put *fast* *k-1* nodes after *slow*. This means that the first node for swapping is at the initial position of *fast*.

When *fast* is at *5*, *slow* is at *4*, which is the second node whose value will be swapped. In other words, we save the second node for swapping when *fast* reaches the last node (*fast.next* is *null*). For that, the distance between *slow* and *fast* must be constant; this is achieved by moving them both one node at a time until *fast* reaches the end.

**Algorithm**

Let\'s use two more pointers *first* and *second*, denoting the nodes for swapping

1. Put *slow* at *head*, and put *fast* *k-1* nodes after *slow*.
2. *first* = *fast*.
3. If *fast* isn\'t already at the last node, move *slow* and *fast* one node further until *fast.next == null*
4. *second* = *slow*
5. Swap the values of *first* and *second*

**Implementation**

**Discussion**

We traverse the list only once, therefore the time complexity is *O(n)*
We store only 4 pointers for every list; thus, the space complexity is constant: *O(1)*

**Update**

Keeping in mind the constraints , the line  isn\'t needed here, and  can be replaced by a simple ``while (fast.next != null)```

_Explanation source: [original post](https://leetcode.com/problems/swapping-nodes-in-a-linked-list/solutions/1009918/)_

```java
import java.util.*;

/*----------------------------
  Time Complexity : O(n)
  Space Complexity : O(1)
----------------------------*/  
public class Solution1721_SwappingNodesInALinkedList {
    public ListNode swapNodes(ListNode head, int k) {
        ListNode cur = head;
        for(int i = 0; i < k-1; i++) 
            cur = cur.next;

        ListNode left = cur;
        ListNode right = head;
        while(cur.next != null) {
            cur = cur.next;
            right = right.next;
        }

        int temp = left.val;
        left.val = right.val;
        right.val = temp;

        return head;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1721_SwappingNodesInALinkedListTest.java`](../../../../../../test/java/leetcode/linked_list/lc_1721_swapping_nodes_in_a_linked_list/java/Solution1721_SwappingNodesInALinkedListTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
