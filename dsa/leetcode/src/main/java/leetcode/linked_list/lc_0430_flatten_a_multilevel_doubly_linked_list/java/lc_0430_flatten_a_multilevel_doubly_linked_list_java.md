<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #430 — Flatten a Multilevel Doubly Linked List

### *Linked Lists · Linked List, Depth-First Search, Doubly-Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#430** | 🟡 Medium | Linked List, Depth-First Search, Doubly-Linked List | [`Solution0430_FlattenAMultilevelDoublyLinkedList.java`](./Solution0430_FlattenAMultilevelDoublyLinkedList.java) | [Open Problem](https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a doubly linked list, which contains nodes that have a next pointer, a previous pointer, and an additional **child pointer**. This child pointer may or may not point to a separate doubly linked list, also containing these special nodes. These child lists may have one or more children of their own, and so on, to produce a **multilevel data structure** as shown in the example below.

Given the `head` of the first level of the list, **flatten** the list so that all the nodes appear in a single-level, doubly linked list. Let `curr` be a node with a child list. The nodes in the child list should appear **after** `curr` and **before** `curr.next` in the flattened list.

Return _the_`head` _of the flattened list. The nodes in the list must have**all** of their child pointers set to _`null`.

**Example 1:**

![](./images/lc_0430_flatten_a_multilevel_doubly_linked_list_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5,6,null,null,null,7,8,9,10,null,null,11,12]
    **Output:** [1,2,3,7,8,11,12,9,10,4,5,6]
    **Explanation:** The multilevel linked list in the input is shown.
    After flattening the multilevel linked list it becomes:
    ![](./images/lc_0430_flatten_a_multilevel_doubly_linked_list_img2.jpg)
    

**Example 2:**

![](./images/lc_0430_flatten_a_multilevel_doubly_linked_list_img3.png)
    
    
    **Input:** head = [1,2,null,3]
    **Output:** [1,3,2]
    **Explanation:** The multilevel linked list in the input is shown.
    After flattening the multilevel linked list it becomes:
    ![](./images/lc_0430_flatten_a_multilevel_doubly_linked_list_img4.jpg)
    

**Example 3:**
    
    
    **Input:** head = []
    **Output:** []
    **Explanation:** There could be empty list in the input.
    

**Constraints:**

  * The number of Nodes will not exceed `1000`.
  * `1 <= Node.val <= 10^5`



**How the multilevel linked list is represented in test cases:**

We use the multilevel linked list from **Example 1** above:
    
    
     1---2---3---4---5---6--NULL
             |
             7---8---9---10--NULL
                 |
                 11--12--NULL

The serialization of each level is as follows:
    
    
    [1,2,3,4,5,6,null]
    [7,8,9,10,null]
    [11,12,null]
    

To serialize all levels together, we will add nulls in each level to signify no node connects to the upper node of the previous level. The serialization becomes:
    
    
    [1,    2,    3, 4, 5, 6, null]
                 |
    [null, null, 7,    8, 9, 10, null]
                       |
    [            null, 11, 12, null]
    

Merging the serialization of each level and removing trailing nulls we obtain:
    
    
    [1,2,3,4,5,6,null,null,null,7,8,9,10,null,null,11,12]

---

## ☕ Java Solutions

### 💡 Approach 1: ⚡ Most People Use Recursion. I Used This Instead (99% Faster to Understand) — [`Solution0430_FlattenAMultilevelDoublyLinkedList.java`](./Solution0430_FlattenAMultilevelDoublyLinkedList.java)

#### 📝 Explanation

**Approach**

Iterate through the list using a current pointer
When current node has a child:

    1. Save the next node (the "after" part)

    2. Find the tail of the child chain

    3. Connect child tail to the saved next node

    4. Connect current node to child head

    5. Clear the child pointer

Continue iteration - the algorithm naturally processes nested children
Return the original head
<!-- Describe your first thoughts on how to solve this problem. -->

**Complexity**

- Time complexity: O(n) - every node is visited just once
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/solutions/7072461/)_

```java
import java.util.*;

public class Solution0430_FlattenAMultilevelDoublyLinkedList {
    public Node flatten(Node head) {
        if (head == null) {
            return null;
        }

        Node curr = head;
        while(curr != null) {
            if (curr.child != null) {
                Node nextNode = curr.next;
                
                // find the tail of the child
                Node childTail = curr.child;
                while (childTail.next != null) {
                    childTail = childTail.next;
                }
                
                // connect child tail with the nextNode
                if(nextNode != null) {
                    childTail.next = nextNode;
                    nextNode.prev = childTail;
                }

                // connect child with current
                curr.next = curr.child;
                curr.child.prev = curr;
                curr.child = null;
            }
            curr = curr.next;
        }
        return head;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0430_FlattenAMultilevelDoublyLinkedListTest.java`](../../../../../../test/java/leetcode/linked_list/lc_0430_flatten_a_multilevel_doubly_linked_list/java/Solution0430_FlattenAMultilevelDoublyLinkedListTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
