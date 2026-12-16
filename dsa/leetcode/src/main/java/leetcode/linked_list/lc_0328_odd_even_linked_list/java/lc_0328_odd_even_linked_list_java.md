<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #328 — Odd Even Linked List

### *Linked Lists · Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#328** | 🟡 Medium | Linked List | [`Solution0328_OddEvenLinkedList.java`](./Solution0328_OddEvenLinkedList.java) | [Open Problem](https://leetcode.com/problems/odd-even-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a singly linked list, group all the nodes with odd indices together followed by the nodes with even indices, and return _the reordered list_.

The **first** node is considered **odd** , and the **second** node is **even** , and so on.

Note that the relative order inside both the even and odd groups should remain as it was in the input.

You must solve the problem in `O(1)` extra space complexity and `O(n)` time complexity.

**Example 1:**

![](./images/lc_0328_odd_even_linked_list_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5]
    **Output:** [1,3,5,2,4]
    

**Example 2:**

![](./images/lc_0328_odd_even_linked_list_img2.jpg)
    
    
    **Input:** head = [2,1,3,5,6,4,7]
    **Output:** [2,3,6,7,1,5,4]
    

**Constraints:**

  * The number of nodes in the linked list is in the range `[0, 10^4]`.
  * `-10^6 <= Node.val <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Odd Even Linked List ✌️Beats 100%|| Notes++ || Java, C++, Python — [`Solution0328_OddEvenLinkedList.java`](./Solution0328_OddEvenLinkedList.java)

#### 📝 Explanation

**Complexity**

**NOTES (Intuition & Approach)**

_Explanation source: [original post](https://leetcode.com/problems/odd-even-linked-list/solutions/6515680/)_

```java
import java.util.*;

public class Solution0328_OddEvenLinkedList {
    public ListNode oddEvenList(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode odd = head, even = head.next, evenHead = even;
        while(even!=null && even.next != null){
            odd.next = even.next;
            odd = odd.next;
            even.next = even.next.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0328_OddEvenLinkedListTest.java`](../../../../../../test/java/leetcode/linked_list/lc_0328_odd_even_linked_list/java/Solution0328_OddEvenLinkedListTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
