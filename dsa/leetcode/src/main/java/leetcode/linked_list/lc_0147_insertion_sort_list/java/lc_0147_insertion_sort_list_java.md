<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #147 — Insertion Sort List

### *Linked Lists · Linked List, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#147** | 🟡 Medium | Linked List, Sorting | [`Solution0147_InsertionSortList_Approach1.java`](./Solution0147_InsertionSortList_Approach1.java) · [`Solution0147_InsertionSortList_Approach2.java`](./Solution0147_InsertionSortList_Approach2.java) | [Open Problem](https://leetcode.com/problems/insertion-sort-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a singly linked list, sort the list using **insertion sort** , and return _the sorted list's head_.

The steps of the **insertion sort** algorithm:

  1. Insertion sort iterates, consuming one input element each repetition and growing a sorted output list.
  2. At each iteration, insertion sort removes one element from the input data, finds the location it belongs within the sorted list and inserts it there.
  3. It repeats until no input elements remain.



The following is a graphical example of the insertion sort algorithm. The partially sorted list (black) initially contains only the first element in the list. One element (red) is removed from the input data and inserted in-place into the sorted list with each iteration.

![](./images/lc_0147_insertion_sort_list_img1.gif)

**Example 1:**

![](./images/lc_0147_insertion_sort_list_img2.jpg)
    
    
    **Input:** head = [4,2,1,3]
    **Output:** [1,2,3,4]
    

**Example 2:**

![](./images/lc_0147_insertion_sort_list_img3.jpg)
    
    
    **Input:** head = [-1,5,3,4,0]
    **Output:** [-1,0,3,4,5]
    

**Constraints:**

  * The number of nodes in the list is in the range `[1, 5000]`.
  * `-5000 <= Node.val <= 5000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0147_InsertionSortList_Approach1.java`](./Solution0147_InsertionSortList_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

public ListNode insertionSortList(ListNode head) {
    \t\tif( head == null ){
    \t\t\treturn head;
    \t\t}
    \t\t
    \t\tListNode helper = new ListNode(0); //new starter of the sorted list
    \t\tListNode cur = head; //the node will be inserted
    \t\tListNode pre = helper; //insert node between pre and pre.next
    \t\tListNode next = null; //the next node will be inserted
    \t\t//not the end of input list
    \t\twhile( cur != null ){
    \t\t\tnext = cur.next;
    \t\t\t//find the right place to insert
    \t\t\twhile( pre.next != null && pre.next.val < cur.val ){
    \t\t\t\tpre = pre.next;
    \t\t\t}
    \t\t\t//insert between pre and pre.next
    \t\t\tcur.next = pre.next;
    \t\t\tpre.next = cur;
    \t\t\tpre = helper;
    \t\t\tcur = next;
    \t\t}
    \t\t
    \t\treturn helper.next;
    \t}

_Explanation source: [original post](https://leetcode.com/problems/insertion-sort-list/solutions/46420/)_

```java
import java.util.*;

public class Solution0147_InsertionSortList_Approach1 {
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode();
        ListNode curr = head;

        while (curr != null) {
            // At each iteration, we insert an element into the resulting list.
            ListNode prev = dummy;

            // find the position to insert the current node
            while (prev.next != null && prev.next.val <= curr.val) {
                prev = prev.next;
            }

            ListNode next = curr.next;
            // insert the current node to the new list
            curr.next = prev.next;
            prev.next = curr;

            // moving on to the next iteration
            curr = next;
        }

        return dummy.next;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0147_InsertionSortList_Approach2.java`](./Solution0147_InsertionSortList_Approach2.java)

```java
import java.util.*;

public class Solution0147_InsertionSortList_Approach2 {
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(0, head);

        ListNode prev = head;
        ListNode cur = head.next;
        while (cur != null) {
            if (prev.val <= cur.val) {
                prev = cur;
                cur = cur.next;
            } else {
                ListNode elem = dummy;
                while (elem.next.val < cur.val) {
                    elem = elem.next;
                }

                prev.next = cur.next;
                cur.next = elem.next;
                elem.next = cur;

                cur = prev.next;
            }
        }

        return dummy.next;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0147_InsertionSortList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0147_insertion_sort_list/java/Solution0147_InsertionSortList_Approach1Test.java)
- [`Solution0147_InsertionSortList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0147_insertion_sort_list/java/Solution0147_InsertionSortList_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
