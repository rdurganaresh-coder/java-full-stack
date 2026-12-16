<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #1836 — Remove Duplicates From an Unsorted Linked List

### *Linked Lists · Hash Table, Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1836** | 🟡 Medium | Hash Table, Linked List | [`Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach1.java`](./Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach1.java) · [`Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach2.java`](./Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach2.java) | [Open Problem](https://leetcode.com/problems/remove-duplicates-from-an-unsorted-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/remove-duplicates-from-an-unsorted-linked-list/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach1.java`](./Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach1.java)

```java
import java.util.*;

public class Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach1 {

    public ListNode deleteDuplicatesUnsorted(ListNode head) {
        ListNode dummy = new ListNode(-1, head);
        Map<Integer, Integer> frequency = new HashMap<Integer, Integer>();
        ListNode temp = head, current = dummy.next, prev = dummy;

        // Count occurrences of each value in the linked list.
        while (temp != null) {
            frequency.put(temp.val, frequency.getOrDefault(temp.val, 0) + 1);
            temp = temp.next;
        }

        // Traverse the list and remove nodes with values that appear more than
        // once.
        while (current != null) {
            if (frequency.get(current.val) > 1) {
                // Delete current node from the list
                prev.next = current.next;
            } else {
                prev = current;
            }
            current = current.next;
        }
        return dummy.next;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach2.java`](./Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach2.java)

```java
import java.util.*;

public class Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach2 {

    public ListNode deleteDuplicatesUnsorted(ListNode head) {
        HashMap<Integer, Integer> frequency = new HashMap<>();
        countFrequencies(head, frequency);
        return deleteDuplicatesUnsortedHelper(head, frequency);
    }

    // Count the frequency of each value in the list
    private void countFrequencies(
        ListNode head,
        HashMap<Integer, Integer> frequency
    ) {
        ListNode current = head;
        while (current != null) {
            frequency.put(
                current.val,
                frequency.getOrDefault(current.val, 0) + 1
            );
            current = current.next;
        }
    }

    // Recursively delete duplicates based on the frequency map
    private ListNode deleteDuplicatesUnsortedHelper(
        ListNode head,
        HashMap<Integer, Integer> frequency
    ) {
        if (head == null) {
            return null;
        }

        // Recursive call for the next node
        ListNode updatedNextNode = deleteDuplicatesUnsortedHelper(
            head.next,
            frequency
        );
        head.next = updatedNextNode;

        // If the current node is a duplicate, return the updated next node
        if (frequency.get(head.val) > 1) {
            return updatedNextNode;
        }

        // Otherwise, return the current node
        return head;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1836_remove_duplicates_from_an_unsorted_linked_list/java/Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach1Test.java)
- [`Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1836_remove_duplicates_from_an_unsorted_linked_list/java/Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
