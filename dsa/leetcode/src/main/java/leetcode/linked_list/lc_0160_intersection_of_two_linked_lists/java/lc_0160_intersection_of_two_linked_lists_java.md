<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #160 — Intersection of Two Linked Lists

### *Linked Lists · Hash Table, Linked List, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#160** | 🟢 Easy | Hash Table, Linked List, Two Pointers | [`Solution0160_IntersectionOfTwoLinkedLists_Approach1.java`](./Solution0160_IntersectionOfTwoLinkedLists_Approach1.java) · [`Solution0160_IntersectionOfTwoLinkedLists_Approach2.java`](./Solution0160_IntersectionOfTwoLinkedLists_Approach2.java) · [`Solution0160_IntersectionOfTwoLinkedLists_Approach3.java`](./Solution0160_IntersectionOfTwoLinkedLists_Approach3.java) | [Open Problem](https://leetcode.com/problems/intersection-of-two-linked-lists/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the heads of two singly linked-lists `headA` and `headB`, return _the node at which the two lists intersect_. If the two linked lists have no intersection at all, return `null`.

For example, the following two linked lists begin to intersect at node `c1`:

![](./images/lc_0160_intersection_of_two_linked_lists_img1.png)

The test cases are generated such that there are no cycles anywhere in the entire linked structure.

**Note** that the linked lists must **retain their original structure** after the function returns.

**Custom Judge:**

The inputs to the **judge** are given as follows (your program is **not** given these inputs):

  * `intersectVal` \- The value of the node where the intersection occurs. This is `0` if there is no intersected node.
  * `listA` \- The first linked list.
  * `listB` \- The second linked list.
  * `skipA` \- The number of nodes to skip ahead in `listA` (starting from the head) to get to the intersected node.
  * `skipB` \- The number of nodes to skip ahead in `listB` (starting from the head) to get to the intersected node.



The judge will then create the linked structure based on these inputs and pass the two heads, `headA` and `headB` to your program. If you correctly return the intersected node, then your solution will be **accepted**.

**Example 1:**

![](./images/lc_0160_intersection_of_two_linked_lists_img2.png)
    
    
    **Input:** intersectVal = 8, listA = [4,1,8,4,5], listB = [5,6,1,8,4,5], skipA = 2, skipB = 3
    **Output:** Intersected at '8'
    **Explanation:** The intersected node's value is 8 (note that this must not be 0 if the two lists intersect).
    From the head of A, it reads as [4,1,8,4,5]. From the head of B, it reads as [5,6,1,8,4,5]. There are 2 nodes before the intersected node in A; There are 3 nodes before the intersected node in B.
    - Note that the intersected node's value is not 1 because the nodes with value 1 in A and B (2^nd node in A and 3^rd node in B) are different node references. In other words, they point to two different locations in memory, while the nodes with value 8 in A and B (3^rd node in A and 4^th node in B) point to the same location in memory.
    

**Example 2:**

![](./images/lc_0160_intersection_of_two_linked_lists_img3.png)
    
    
    **Input:** intersectVal = 2, listA = [1,9,1,2,4], listB = [3,2,4], skipA = 3, skipB = 1
    **Output:** Intersected at '2'
    **Explanation:** The intersected node's value is 2 (note that this must not be 0 if the two lists intersect).
    From the head of A, it reads as [1,9,1,2,4]. From the head of B, it reads as [3,2,4]. There are 3 nodes before the intersected node in A; There are 1 node before the intersected node in B.
    

**Example 3:**

![](./images/lc_0160_intersection_of_two_linked_lists_img4.png)
    
    
    **Input:** intersectVal = 0, listA = [2,6,4], listB = [1,5], skipA = 3, skipB = 2
    **Output:** No intersection
    **Explanation:** From the head of A, it reads as [2,6,4]. From the head of B, it reads as [1,5]. Since the two lists do not intersect, intersectVal must be 0, while skipA and skipB can be arbitrary values.
    Explanation: The two lists do not intersect, so return null.
    

**Constraints:**

  * The number of nodes of `listA` is in the `m`.
  * The number of nodes of `listB` is in the `n`.
  * `1 <= m, n <= 3 * 10^4`
  * `1 <= Node.val <= 10^5`
  * `0 <= skipA <= m`
  * `0 <= skipB <= n`
  * `intersectVal` is `0` if `listA` and `listB` do not intersect.
  * `intersectVal == listA[skipA] == listB[skipB]` if `listA` and `listB` intersect.



**Follow up:** Could you write a solution that runs in `O(m + n)` time and use only `O(1)` memory?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】This is based on the same principle as 3 + 2 = 5 and 2 + 3 = 5. — [`Solution0160_IntersectionOfTwoLinkedLists_Approach1.java`](./Solution0160_IntersectionOfTwoLinkedLists_Approach1.java)

#### 📝 Explanation

**Intuition**

This is based on the same principle as 3 + 2 = 5 and 2 + 3 = 5.

---

**Solution Video**

**[⭐️ 160. Intersection of Two Linked Lists video is available from here](https://youtu.be/LbuDalPLFX4)**

Thank you for your support!

---

**Approach**

Let's think about the question with a small example.

In this case, we can find intersection node(=`8`) very easily.
How about this.

This case is also easy. Just move one by one, then find `8` from `A` and `B` at the same time.

How about this.

In this case, if we move one by one we can't find `8` at the same time.

---

◽️ Question

How can we make the two lists the same length?

---

My strategy is to connect both lists with each other.

**This is based on the same principle as 3 + 2 = 5 and 2 + 3 = 5.**

---

⭐️ Points

When we reach end of lists, go back to head of other list, so that we can find intersection at some point.

---

Let's think about whole lists.

Let's see null case quickly!

We are pointing `null` at the same time.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(m + n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1: Initialize Two Pointers**

- **Explanation**:
  Two pointers, `lista` and `listb`, are initialized to the heads of the two input linked lists (`headA` and `headB`). These pointers will traverse the lists to find the intersection point.

---

**Step 2: Traverse Until the Pointers Meet**

- **Explanation**:
  The loop continues as long as `lista` and `listb` do not point to the same node. If there is an intersection, they will eventually meet at the intersecting node. If not, both pointers will reach `None` at the same time, breaking the loop.

---

**Step 3: Move the Pointers Forward**

- **Explanation**:
  - If `lista` is not `None`, it moves to the next node (`lista.next`). Otherwise, it switches to the head of the other list (`headB`).
  - Similarly, if `listb` is not `None`, it moves to the next node (`listb.next`). Otherwise, it switches to the head of the other list (`headA`).

  **Why switch to the other list?**
  - When a pointer reaches the end of one list and switches to the other, the difference in lengths between the two lists is neutralized. This ensures that both pointers traverse the same total distance before meeting.

---

**Step 4: Return the Intersection Node**

- **Explanation**:
  - At this point, the loop has exited, meaning `lista` and `listb` are pointing to the same node.
  - If there is an intersection, this node is the intersecting node. If there is no intersection, both pointers are `None`, and the function returns `None`.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**Next Question**

**[⭐️ 290. Word Pattern is available from here](https://youtu.be/YsRiS4xqUso)**

_Explanation source: [original post](https://leetcode.com/problems/intersection-of-two-linked-lists/solutions/7313924/)_

```java
import java.util.*;

public class Solution0160_IntersectionOfTwoLinkedLists_Approach1 {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode lista = headA;
        ListNode listb = headB;

        while (lista != listb) {
            lista = (lista != null) ? lista.next : headB;
            listb = (listb != null) ? listb.next : headA;
        }

        return lista;        
    }
}
```

### 💡 Approach 2: Clear Initution with clean code 😌 — [`Solution0160_IntersectionOfTwoLinkedLists_Approach2.java`](./Solution0160_IntersectionOfTwoLinkedLists_Approach2.java)

#### 📝 Explanation

**Intuition**

**The Mathematical Logic**

Let's break the paths down into three distinct segments:
a: The length of the unique part of List A before the intersection.
b: The length of the unique part of List B before the intersection.
c: The length of the shared overlapping segment after the intersection.

If the two lists are of different lengths (a ≠ b), two standard pointers walking at the same speed will reach the intersection point at different times.To fix this, the algorithm forces each pointer to walk the path of both lists:
Pointer A travels: List A + List B prefix = a + c + b.Pointer B travels: List B + List A prefix = b + c + a.Because addition is commutative (a + c + b = b + c + a), both pointers will have traveled the exact same number of nodes by the time they reach the end of their second path redirected sequences.

**Approach**

1. Initialize two pointers `a` and `b` starting at `headA` and `headB` respectively
2. Traverse both lists at the same speed
3. When a pointer reaches the end of its list, redirect it to the head of the other list
4. The loop stops when `a === b`—this is either our intersection node or `null` (no intersection)
5. Return that node

**Complexity**

- **Time complexity**: \(O(m + n)\) — each pointer traverses both lists in the worst case
- **Space complexity**: \(O(1)\) — no extra data structures, just two pointers

_Explanation source: [original post](https://leetcode.com/problems/intersection-of-two-linked-lists/solutions/8340111/)_

```java
import java.util.*;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution0160_IntersectionOfTwoLinkedLists_Approach2 {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA;
        ListNode b = headB;
        
        while (a != b) {
            a = a != null ? a.next : headB;
            b = b != null ? b.next : headA;
        }
        
        return a;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0160_IntersectionOfTwoLinkedLists_Approach3.java`](./Solution0160_IntersectionOfTwoLinkedLists_Approach3.java)

```java
import java.util.*;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution0160_IntersectionOfTwoLinkedLists_Approach3 {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while (a != b) {
            a = (a != null) ? a.next : headB;
            b = (b != null) ? b.next : headA;
        }
        return a;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0160_IntersectionOfTwoLinkedLists_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0160_intersection_of_two_linked_lists/java/Solution0160_IntersectionOfTwoLinkedLists_Approach1Test.java)
- [`Solution0160_IntersectionOfTwoLinkedLists_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0160_intersection_of_two_linked_lists/java/Solution0160_IntersectionOfTwoLinkedLists_Approach2Test.java)
- [`Solution0160_IntersectionOfTwoLinkedLists_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0160_intersection_of_two_linked_lists/java/Solution0160_IntersectionOfTwoLinkedLists_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
