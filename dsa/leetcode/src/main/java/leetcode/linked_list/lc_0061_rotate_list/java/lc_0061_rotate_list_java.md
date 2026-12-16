<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #61 — Rotate List

### *Linked Lists · Linked List, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#61** | 🟡 Medium | Linked List, Two Pointers | [`Solution0061_RotateList_Approach1.java`](./Solution0061_RotateList_Approach1.java) · [`Solution0061_RotateList_Approach2.java`](./Solution0061_RotateList_Approach2.java) · [`Solution0061_RotateList_Approach3.java`](./Solution0061_RotateList_Approach3.java) | [Open Problem](https://leetcode.com/problems/rotate-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a linked list, rotate the list to the right by `k` places.

**Example 1:**

![](./images/lc_0061_rotate_list_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5], k = 2
    **Output:** [4,5,1,2,3]
    

**Example 2:**

![](./images/lc_0061_rotate_list_img2.jpg)
    
    
    **Input:** head = [0,1,2], k = 4
    **Output:** [2,0,1]
    

**Constraints:**

  * The number of nodes in the list is in the range `[0, 500]`.
  * `-100 <= Node.val <= 100`
  * `0 <= k <= 2 * 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Find new head — [`Solution0061_RotateList_Approach1.java`](./Solution0061_RotateList_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

In this problem, we’re supposed to rotate a linked list to the right by k times. But rotating the list step by step and reconnecting nodes every time is kind of a pain, right? There's actually a simpler way to do it.

My idea is to figure out what the new head of the list will be after all the rotations, and then just rearrange the pointers once. That’s it.

Let’s say k = 2. That means we rotate the list to the right two times. So the new head will be the node that’s 2nd from the end. If k = 3, the new head will be the 3rd from the end, and so on.

There’s a really simple formula to find that spot:

But here’s the trick — in the actual code, we don’t want to stop at the new head. We want to stop right before it. Why? Because we need to cut the list there, and since it’s a singly linked list, we can’t go backward from the new head. We can only go forward.

So instead, we stop at:

and then break the link after that node.

Now, one problem: what if k is bigger than the length of the list? Like, what if k = 7 but the list only has 5 elements?

Then 5 - 7 - 1 = -3, which obviously doesn’t work.

But here’s the thing — rotating the list 5 times brings it back to where it started. So rotating it 7 times is the same as rotating it 2 times. (Because 7 % 5 = 2.)

So instead of just using k, we use:

That way, it doesn’t matter how big k is — it always gives us the right number of rotations.

And that's it. Once you figure out where the new head is supposed to be, the rest is just pointer rearranging.

In Python,

If you want to check visualization for linked list and pointers, please watch the video above!

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/rotate-list/solutions/6870528/)_

```java
import java.util.*;

public class Solution0061_RotateList_Approach1 {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null) return head;

        int length = 1;
        ListNode dummy = head;

        while (dummy.next != null) {
            dummy = dummy.next;
            length++;
        }

        int position = k % length;
        if (position == 0) return head;

        ListNode current = head;
        for (int i = 0; i < length - position - 1; i++) {
            current = current.next;
        }

        ListNode newHead = current.next;
        current.next = null;
        dummy.next = head;

        return newHead;        
    }
}
```

### 💡 Approach 2: circular Linked List + Two Pointer traversal | Beats 100% | video solution available — [`Solution0061_RotateList_Approach2.java`](./Solution0061_RotateList_Approach2.java)

#### 📝 Explanation

**Intuition**

steps:
1. edge cases: 0 node or 1 node or k=0 (0 rotation) then return the original linked list
2. find the length of the list and the end node
3. reduce k using length as k = k%n where n is the length of the linked list
4. convert the linked list into a circular linked list
5. we have to shift k nodes, so the new head node will be (n-k)th node in 0-based indexing
6. so we take n-k-1 steps and then get our new head and new tail
7. return the new head

_Explanation source: [original post](https://leetcode.com/problems/rotate-list/solutions/8141595/)_

```java
import java.util.*;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
public class Solution0061_RotateList_Approach2 {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Step 1: find length and tail
        int n = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            n++;
        }

        // Step 2: reduce k
        k = k % n;
        if (k == 0) {
            return head;
        }

        // Step 3: make circular
        tail.next = head;

        // Step 4: find new tail
        int steps = n - k;
        ListNode newTail = head;
        for (int i = 1; i < steps; i++) {
            newTail = newTail.next;
        }

        // Step 5: break
        ListNode newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0061_RotateList_Approach3.java`](./Solution0061_RotateList_Approach3.java)

```java
import java.util.*;

//TC: O(n) + O(n- (n % k)) ~ O(n)
//SC: O(1)

public class Solution0061_RotateList_Approach3 {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0)
            return head;

        int l = 1; // length of list
        ListNode temp = head;

        // calculate the list's length
        while (temp.next != null) {
            l++;
            temp = temp.next;
        }

        temp.next = head; // make the list cyclic
        k = k % l; // handles the case where k>l
        k = l - k;

        while (k > 0) {
            temp = temp.next;
            k--;
        }
        head = temp.next;
        temp.next = null;

        return head;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0061_RotateList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0061_rotate_list/java/Solution0061_RotateList_Approach1Test.java)
- [`Solution0061_RotateList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0061_rotate_list/java/Solution0061_RotateList_Approach2Test.java)
- [`Solution0061_RotateList_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0061_rotate_list/java/Solution0061_RotateList_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
