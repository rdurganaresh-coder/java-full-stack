<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #3063 — Linked List Frequency

### *Linked Lists · Hash Table, Linked List, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3063** | 🟢 Easy | Hash Table, Linked List, Counting | [`Solution3063_LinkedListFrequency_Approach1.java`](./Solution3063_LinkedListFrequency_Approach1.java) · [`Solution3063_LinkedListFrequency_Approach2.java`](./Solution3063_LinkedListFrequency_Approach2.java) | [Open Problem](https://leetcode.com/problems/linked-list-frequency/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/linked-list-frequency/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3063_LinkedListFrequency_Approach1.java`](./Solution3063_LinkedListFrequency_Approach1.java)

```java
import java.util.*;

public class Solution3063_LinkedListFrequency_Approach1 {
    public ListNode frequenciesOfElements(ListNode head) {
        int maxValue = 100000; // Maximum element value 
        int[] frequencies = new int[maxValue];
        ListNode current = head;

        // Find the frequency of each element
        while (current != null) {
            frequencies[current.val - 1]++;
            current = current.next;
        }

        ListNode freqHead = new ListNode(0);
        current = freqHead;

        // Create a linked list of the frequencies of the elements
        for (int i = 0; i < maxValue; i++) {
            if (frequencies[i] > 0) {
                current.next = new ListNode(frequencies[i]);
                current = current.next;
            }
        }
        return freqHead.next;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3063_LinkedListFrequency_Approach2.java`](./Solution3063_LinkedListFrequency_Approach2.java)

```java
import java.util.*;

public class Solution3063_LinkedListFrequency_Approach2 {
    public ListNode frequenciesOfElements(ListNode head) {
        Map<Integer, ListNode> frequencies = new HashMap<>();
        ListNode current = head;
        ListNode freqHead = null;

        // Process the linked list, storing
        // frequency ListNodes in the hashtable 
        while (current != null) {
            // Increment frequency of existing element
            if (frequencies.containsKey(current.val)) {
                ListNode frequencyNode = frequencies.get(current.val);
                frequencyNode.val += 1;
            // New element, create hashtable entry with frequency node
            } else {
                ListNode newFrequencyNode = new ListNode(1, freqHead);
                frequencies.put(current.val, newFrequencyNode);
                freqHead = newFrequencyNode;
            }
            current = current.next;
        }
        return freqHead;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3063_LinkedListFrequency_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_3063_linked_list_frequency/java/Solution3063_LinkedListFrequency_Approach1Test.java)
- [`Solution3063_LinkedListFrequency_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_3063_linked_list_frequency/java/Solution3063_LinkedListFrequency_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
