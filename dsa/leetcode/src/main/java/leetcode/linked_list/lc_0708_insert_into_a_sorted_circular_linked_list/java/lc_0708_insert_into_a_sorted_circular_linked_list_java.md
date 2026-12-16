<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #708 — Insert into a Sorted Circular Linked List

### *Linked Lists · Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#708** | 🟡 Medium | Linked List | [`Solution0708_InsertIntoASortedCircularLinkedList.java`](./Solution0708_InsertIntoASortedCircularLinkedList.java) | [Open Problem](https://leetcode.com/problems/insert-into-a-sorted-circular-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/insert-into-a-sorted-circular-linked-list/)._

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0708_InsertIntoASortedCircularLinkedList.java`](./Solution0708_InsertIntoASortedCircularLinkedList.java)

```java
import java.util.*;

public class Solution0708_InsertIntoASortedCircularLinkedList {
    public Node insert(Node head, int insertVal) {
        Node node = new Node(insertVal);
        if (head == null) {
            node.next = node;
            return node;
        }
        Node prev = head, curr = head.next;
        while (curr != head) {
            if ((prev.val <= insertVal && insertVal <= curr.val) 
            || (prev.val > curr.val && (insertVal >= prev.val || insertVal <= curr.val))){
                break;
            }
            prev = curr;
            curr = curr.next;
        }
        prev.next = node;
        node.next = curr;
        return head;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0708_InsertIntoASortedCircularLinkedListTest.java`](../../../../../../test/java/leetcode/linked_list/lc_0708_insert_into_a_sorted_circular_linked_list/java/Solution0708_InsertIntoASortedCircularLinkedListTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
