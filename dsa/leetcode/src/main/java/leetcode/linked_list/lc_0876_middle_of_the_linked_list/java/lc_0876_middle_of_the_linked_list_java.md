<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #876 — Middle of the Linked List

### *Linked Lists · Linked List, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#876** | 🟢 Easy | Linked List, Two Pointers | [`Solution0876_MiddleOfTheLinkedList_Approach1.java`](./Solution0876_MiddleOfTheLinkedList_Approach1.java) · [`Solution0876_MiddleOfTheLinkedList_Approach2.java`](./Solution0876_MiddleOfTheLinkedList_Approach2.java) · [`Solution0876_MiddleOfTheLinkedList_Approach3.java`](./Solution0876_MiddleOfTheLinkedList_Approach3.java) | [Open Problem](https://leetcode.com/problems/middle-of-the-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a singly linked list, return _the middle node of the linked list_.

If there are two middle nodes, return **the second middle** node.

**Example 1:**

![](./images/lc_0876_middle_of_the_linked_list_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5]
    **Output:** [3,4,5]
    **Explanation:** The middle node of the list is node 3.
    

**Example 2:**

![](./images/lc_0876_middle_of_the_linked_list_img2.jpg)
    
    
    **Input:** head = [1,2,3,4,5,6]
    **Output:** [4,5,6]
    **Explanation:** Since the list has two middle nodes with values 3 and 4, we return the second one.
    

**Constraints:**

  * The number of nodes in the list is in the range `[1, 100]`.
  * `1 <= Node.val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Middle Of The Linked List 🚄 || Beats 100%🔥 || Notes++ || Java, C++, Python — [`Solution0876_MiddleOfTheLinkedList_Approach1.java`](./Solution0876_MiddleOfTheLinkedList_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

**Complexity**

**NOTES**

_Explanation source: [original post](https://leetcode.com/problems/middle-of-the-linked-list/solutions/6515564/)_

```java
import java.util.*;

public class Solution0876_MiddleOfTheLinkedList_Approach1 {
    public ListNode middleNode(ListNode head) {
        if(head==null || head.next == null) return head;
        ListNode slow=head,fast=head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
```

### 💡 Approach 2: simple solution for beginners — [`Solution0876_MiddleOfTheLinkedList_Approach2.java`](./Solution0876_MiddleOfTheLinkedList_Approach2.java)

#### 📝 Explanation

**Intuition**

So we have to return the middle of the linked list.
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
So the approach is simple, as we are having the linked list even when we return a single node we get the complete next list so we traverse until the middle of the list and return that node.

Here we cannot traverse back in a linear linked list as we only have the next address field but not the previous one.
We will be having two pointers, one as fast and the other as slow.
the fast pointer when reaches to the end of the list the slow pointer should be at the middle.

This could be possible when we start the fast pointer with the double of the slow.
That is when slow is at i pos the fast will be at 2i.

Which will be when fast pointer reaches at n, which is the last node then the slow pointer would be at the half of n which is n/2 and so called middle node of the list and we return that slow pointer which makes the complete left list to be returned.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/middle-of-the-linked-list/solutions/6994595/)_

```java
import java.util.*;

public class Solution0876_MiddleOfTheLinkedList_Approach2 {
    public ListNode middleNode(ListNode head) {
        if(head==null)
        return null;
        ListNode slow=head;
        ListNode fast = head;
        while(fast!=null&&fast.next!=null)
        {
            fast=fast.next.next;
            slow=slow.next;
        }
        return slow;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0876_MiddleOfTheLinkedList_Approach3.java`](./Solution0876_MiddleOfTheLinkedList_Approach3.java)

```java
import java.util.*;

//fast and slow pointer
public class Solution0876_MiddleOfTheLinkedList_Approach3 {

    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0876_MiddleOfTheLinkedList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0876_middle_of_the_linked_list/java/Solution0876_MiddleOfTheLinkedList_Approach1Test.java)
- [`Solution0876_MiddleOfTheLinkedList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0876_middle_of_the_linked_list/java/Solution0876_MiddleOfTheLinkedList_Approach2Test.java)
- [`Solution0876_MiddleOfTheLinkedList_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0876_middle_of_the_linked_list/java/Solution0876_MiddleOfTheLinkedList_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
