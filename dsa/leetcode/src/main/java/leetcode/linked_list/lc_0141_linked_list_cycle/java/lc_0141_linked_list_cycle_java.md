<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #141 — Linked List Cycle

### *Linked Lists · Hash Table, Linked List, Two Pointers, Floyd's Cycle Finding Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#141** | 🟢 Easy | Hash Table, Linked List, Two Pointers, Floyd's Cycle Finding Algorithm | [`Solution0141_LinkedListCycle_Approach1.java`](./Solution0141_LinkedListCycle_Approach1.java) · [`Solution0141_LinkedListCycle_Approach2.java`](./Solution0141_LinkedListCycle_Approach2.java) | [Open Problem](https://leetcode.com/problems/linked-list-cycle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given `head`, the head of a linked list, determine if the linked list has a cycle in it.

There is a cycle in a linked list if there is some node in the list that can be reached again by continuously following the `next` pointer. Internally, `pos` is used to denote the index of the node that tail's `next` pointer is connected to. **Note that`pos` is not passed as a parameter**.

Return `true` _if there is a cycle in the linked list_. Otherwise, return `false`.

**Example 1:**

![](./images/lc_0141_linked_list_cycle_img1.png)
    
    
    **Input:** head = [3,2,0,-4], pos = 1
    **Output:** true
    **Explanation:** There is a cycle in the linked list, where the tail connects to the 1st node (0-indexed).
    

**Example 2:**

![](./images/lc_0141_linked_list_cycle_img2.png)
    
    
    **Input:** head = [1,2], pos = 0
    **Output:** true
    **Explanation:** There is a cycle in the linked list, where the tail connects to the 0th node.
    

**Example 3:**

![](./images/lc_0141_linked_list_cycle_img3.png)
    
    
    **Input:** head = [1], pos = -1
    **Output:** false
    **Explanation:** There is no cycle in the linked list.
    

**Constraints:**

  * The number of the nodes in the list is in the range `[0, 10^4]`.
  * `-10^5 <= Node.val <= 10^5`
  * `pos` is `-1` or a **valid index** in the linked-list.



**Follow up:** Can you solve it using `O(1)` (i.e. constant) memory?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Using two pointers — [`Solution0141_LinkedListCycle_Approach1.java`](./Solution0141_LinkedListCycle_Approach1.java)

#### 📝 Explanation

**Intuition**

The main idea to solve the question of detecting a cycle in a singly-linked list is to use the concept of two pointers: a "slow" pointer that moves one step at a time and a "fast" pointer that moves two steps at a time. By having these two pointers traverse the list simultaneously, if there is a cycle, the fast pointer will eventually catch up to the slow pointer. If there is no cycle, the fast pointer will reach the end of the list.

---

**Solution Video Link**

**[⭐️ "141. Linked List Cycle" video is available from here](https://youtu.be/cBs5ko1ye4Q)**

**In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!**

---

**Approach**

This is based on Python. Other might be different a bit.

1. Initialize `fast` and `slow` pointers to the head of the linked list.
   - `fast` and `slow` are initially pointing to the head of the linked list, which is the starting point.

2. Enter a loop while both `fast` and `fast.next` are not null.
   - This loop will continue until either `fast` or `fast.next` becomes null, indicating the end of the linked list or if there is no cycle.

3. Move the `fast` pointer two steps ahead (`fast = fast.next.next`) and the `slow` pointer one step ahead (`slow = slow.next`).
   - This step simulates the two-pointer traversal where `fast` moves twice as fast as `slow`.

4. Check if `fast` is equal to `slow`.
   - If `fast` and `slow` pointers meet at the same node, it means there is a cycle in the linked list, and we return `True`.

5. If the loop exits without finding a cycle, return `False`.
   - If the loop completes without finding a cycle, it means that the `fast` pointer has reached the end of the list, and there is no cycle. In this case, we return `False`.

This algorithm uses two pointers, `fast` and `slow`, to traverse the linked list. The `fast` pointer moves twice as fast as the `slow` pointer. If there is a cycle, the `fast` pointer will eventually catch up to the `slow` pointer. If there is no cycle, the `fast` pointer will reach the end of the list, and the function will return `False`. This algorithm is an efficient way to detect cycles in a singly-linked list.

---

◽️ Related Video

---

**Complexity**

- Time complexity: O(n)

- Space complexity: O(1)

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**Next Question**

**[⭐️ "268. Missing Number" video is available from here](https://youtu.be/jVn0ZPzfAGk)**

_Explanation source: [original post](https://leetcode.com/problems/linked-list-cycle/solutions/6086375/)_

```java
import java.util.*;

public class Solution0141_LinkedListCycle_Approach1 {
    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            if (fast == slow) {
                return true;
            }
        }

        return false;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0141_LinkedListCycle_Approach2.java`](./Solution0141_LinkedListCycle_Approach2.java)

```java
import java.util.*;

//Fast and slow pointer

public class Solution0141_LinkedListCycle_Approach2 {

    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) return true;
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0141_LinkedListCycle_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0141_linked_list_cycle/java/Solution0141_LinkedListCycle_Approach1Test.java)
- [`Solution0141_LinkedListCycle_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0141_linked_list_cycle/java/Solution0141_LinkedListCycle_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
