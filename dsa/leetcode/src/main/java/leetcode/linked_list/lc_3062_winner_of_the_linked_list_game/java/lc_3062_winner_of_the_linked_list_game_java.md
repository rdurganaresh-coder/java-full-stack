<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #3062 — Winner of the Linked List Game

### *Linked Lists · Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3062** | 🟢 Easy | Linked List | [`Solution3062_WinnerOfTheLinkedListGame_Approach1.java`](./Solution3062_WinnerOfTheLinkedListGame_Approach1.java) · [`Solution3062_WinnerOfTheLinkedListGame_Approach2.java`](./Solution3062_WinnerOfTheLinkedListGame_Approach2.java) | [Open Problem](https://leetcode.com/problems/winner-of-the-linked-list-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/winner-of-the-linked-list-game/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3062_WinnerOfTheLinkedListGame_Approach1.java`](./Solution3062_WinnerOfTheLinkedListGame_Approach1.java)

```java
import java.util.*;

public class Solution3062_WinnerOfTheLinkedListGame_Approach1 {
    public String gameResult(ListNode head) {
        ListNode even = head;
        int evenPoints = 0;
        int oddPoints = 0;

        // Traverse through the linked list assigning points
        while (even != null) {
            ListNode odd = even.next;
            if (even.val > odd.val) {
                evenPoints += 1;
            } else {
                oddPoints += 1;
            }
            even = odd.next;
        }

        // Return the winning team
        if (oddPoints > evenPoints) {
            return "Odd";
        } else if (oddPoints < evenPoints) {
            return "Even";
        } else {
            return "Tie";
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3062_WinnerOfTheLinkedListGame_Approach2.java`](./Solution3062_WinnerOfTheLinkedListGame_Approach2.java)

```java
import java.util.*;

public class Solution3062_WinnerOfTheLinkedListGame_Approach2 {
    public String gameResult(ListNode head) {
        ListNode currentNode = head;
        int pointDifference = 0;

        while (currentNode != null) {
            // Update the point difference based on the comparison of current and next nodes
            if (currentNode.next != null) {
                pointDifference += (currentNode.val > currentNode.next.val) ? 1 : -1;
            }
            
            // Move two steps ahead in the linked list to the next even node
            currentNode = currentNode.next.next;
        }

        // Determine the winner based on the final score difference
        if (pointDifference < 0)
            return "Odd";
        else if (pointDifference > 0)
            return "Even";
        else
            return "Tie";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3062_WinnerOfTheLinkedListGame_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_3062_winner_of_the_linked_list_game/java/Solution3062_WinnerOfTheLinkedListGame_Approach1Test.java)
- [`Solution3062_WinnerOfTheLinkedListGame_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_3062_winner_of_the_linked_list_game/java/Solution3062_WinnerOfTheLinkedListGame_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
