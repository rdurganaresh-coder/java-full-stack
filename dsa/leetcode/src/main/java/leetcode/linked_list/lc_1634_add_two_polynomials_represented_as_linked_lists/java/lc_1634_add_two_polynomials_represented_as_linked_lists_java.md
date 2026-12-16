<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #1634 — Add Two Polynomials Represented as Linked Lists

### *Linked Lists · Linked List, Math, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1634** | 🟡 Medium | Linked List, Math, Two Pointers | [`Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach1.java`](./Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach1.java) · [`Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach2.java`](./Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach2.java) | [Open Problem](https://leetcode.com/problems/add-two-polynomials-represented-as-linked-lists/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/add-two-polynomials-represented-as-linked-lists/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach1.java`](./Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach1.java)

```java
import java.util.*;

public class Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach1 {

    public PolyNode addPoly(PolyNode poly1, PolyNode poly2) {
        // Initialize dummy node and pointer to track the last node
        PolyNode sum = new PolyNode();
        PolyNode current = sum;

        // Use TreeMap with reverse order comparator
        Map<Integer, Integer> map = new TreeMap<>(Collections.reverseOrder());

        // Calculate terms for sum
        processNodes(map, poly1);
        processNodes(map, poly2);

        // Iterate over sorted keys and build sum
        for (int key : map.keySet()) {
            current.next = new PolyNode(map.get(key), key);
            current = current.next;
        }

        return sum.next;
    }

    private void processNodes(Map<Integer, Integer> map, PolyNode node) {
        while (node != null) {
            if (map.containsKey(node.power)) {
                int newCoefficient = node.coefficient + map.get(node.power);
                if (newCoefficient == 0) {
                    map.remove(node.power);
                } else {
                    map.put(node.power, newCoefficient);
                }
            } else {
                map.put(node.power, node.coefficient);
            }
            node = node.next;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach2.java`](./Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach2.java)

```java
import java.util.*;

public class Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach2 {

    public PolyNode addPoly(PolyNode poly1, PolyNode poly2) {
        PolyNode p1 = poly1;
        PolyNode p2 = poly2;
        // initial dummy node
        PolyNode sum = new PolyNode();
        // maintain pointer to last node
        PolyNode current = sum;

        // Maintain two pointers
        while (p1 != null && p2 != null) {
            if (p1.power == p2.power) {
                if (p1.coefficient + p2.coefficient != 0) {
                    current.next = new PolyNode(
                        p1.coefficient + p2.coefficient,
                        p1.power
                    );
                    current = current.next;
                }
                p1 = p1.next;
                p2 = p2.next;
            } else if (p1.power > p2.power) {
                current.next = p1;
                p1 = p1.next;
                current = current.next;
            } else {
                current.next = p2;
                p2 = p2.next;
                current = current.next;
            }
        }
        if (p1 == null) {
            current.next = p2;
        } else {
            current.next = p1;
        }
        return sum.next;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1634_add_two_polynomials_represented_as_linked_lists/java/Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach1Test.java)
- [`Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1634_add_two_polynomials_represented_as_linked_lists/java/Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
