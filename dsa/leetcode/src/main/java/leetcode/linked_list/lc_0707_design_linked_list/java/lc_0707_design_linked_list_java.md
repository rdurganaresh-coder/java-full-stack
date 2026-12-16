<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #707 — Design Linked List

### *Linked Lists · Linked List, Design*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#707** | 🟡 Medium | Linked List, Design | [`Solution0707_DesignLinkedList.java`](./Solution0707_DesignLinkedList.java) | [Open Problem](https://leetcode.com/problems/design-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design your implementation of the linked list. You can choose to use a singly or doubly linked list.  
A node in a singly linked list should have two attributes: `val` and `next`. `val` is the value of the current node, and `next` is a pointer/reference to the next node.  
If you want to use the doubly linked list, you will need one more attribute `prev` to indicate the previous node in the linked list. Assume all nodes in the linked list are **0-indexed**.

Implement the `MyLinkedList` class:

  * `MyLinkedList()` Initializes the `MyLinkedList` object.
  * `int get(int index)` Get the value of the `index^th` node in the linked list. If the index is invalid, return `-1`.
  * `void addAtHead(int val)` Add a node of value `val` before the first element of the linked list. After the insertion, the new node will be the first node of the linked list.
  * `void addAtTail(int val)` Append a node of value `val` as the last element of the linked list.
  * `void addAtIndex(int index, int val)` Add a node of value `val` before the `index^th` node in the linked list. If `index` equals the length of the linked list, the node will be appended to the end of the linked list. If `index` is greater than the length, the node **will not be inserted**.
  * `void deleteAtIndex(int index)` Delete the `index^th` node in the linked list, if the index is valid.



**Example 1:**
    
    
    **Input**
    ["MyLinkedList", "addAtHead", "addAtTail", "addAtIndex", "get", "deleteAtIndex", "get"]
    [[], [1], [3], [1, 2], [1], [1], [1]]
    **Output**
    [null, null, null, null, 2, null, 3]
    
    **Explanation**
    MyLinkedList myLinkedList = new MyLinkedList();
    myLinkedList.addAtHead(1);
    myLinkedList.addAtTail(3);
    myLinkedList.addAtIndex(1, 2);    // linked list becomes 1->2->3
    myLinkedList.get(1);              // return 2
    myLinkedList.deleteAtIndex(1);    // now the linked list is 1->3
    myLinkedList.get(1);              // return 3
    

**Constraints:**

  * `0 <= index, val <= 1000`
  * Please do not use the built-in LinkedList library.
  * At most `2000` calls will be made to `get`, `addAtHead`, `addAtTail`, `addAtIndex` and `deleteAtIndex`.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0707_DesignLinkedList.java`](./Solution0707_DesignLinkedList.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please upvote if my solution and efforts helped you.**

***

_Explanation source: [original post](https://leetcode.com/problems/design-linked-list/solutions/5329230/)_

```java
import java.util.*;

public class Solution0707_DesignLinkedList {
    class ListNode {
        int val;
        ListNode prev;
        ListNode next;
        public ListNode(int val) {
            this.val = val;
            this.prev = null;
            this.next = null;
        }
    }
    
    class MyLinkedList {
    
        ListNode left;
        ListNode right;
    
        public MyLinkedList() {
            left = new ListNode(0);
            right = new ListNode(0);
            left.next = right;
            right.prev = left;
        }
        
        public int get(int index) {
            ListNode cur = left.next;
            while(cur != null && index > 0) {
                cur = cur.next;
                index -= 1;
            }
            if(cur != null && cur != right && index == 0) {
                return cur.val;
            }
            return -1;
        }
        
        public void addAtHead(int val) {
            ListNode node = new ListNode(val);
            ListNode next = left.next;
            ListNode prev = left;
            prev.next = node;
            next.prev = node;
            node.next = next;
            node.prev = prev;
        }
        
        public void addAtTail(int val) {
            ListNode node = new ListNode(val);
            ListNode next = right;
            ListNode prev = right.prev;
            prev.next = node;
            next.prev = node;
            node.next = next;
            node.prev = prev;
        }
        
        public void addAtIndex(int index, int val) {
            ListNode cur = left.next;
            while(cur != null && index > 0) {
                cur = cur.next;
                index -= 1;
            }
            if(cur != null && index == 0) {
                ListNode node = new ListNode(val);
                ListNode next = cur;
                ListNode prev = cur.prev;
                prev.next = node;
                next.prev = node;
                node.next = next;
                node.prev = prev;
            }
        }
        
        public void deleteAtIndex(int index) {
            ListNode cur = left.next;
            while(cur != null && index > 0) {
                cur = cur.next;
                index -= 1;
            }
            if(cur != null && cur != right && index == 0) {
                ListNode next = cur.next;
                ListNode prev = cur.prev;
                next.prev = prev;
                prev.next = next;
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0707_DesignLinkedListTest.java`](../../../../../../test/java/leetcode/linked_list/lc_0707_design_linked_list/java/Solution0707_DesignLinkedListTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
