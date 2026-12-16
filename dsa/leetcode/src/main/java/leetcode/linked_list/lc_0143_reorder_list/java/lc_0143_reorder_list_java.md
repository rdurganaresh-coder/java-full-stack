<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #143 — Reorder List

### *Linked Lists · Linked List, Two Pointers, Stack, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#143** | 🟡 Medium | Linked List, Two Pointers, Stack, Recursion | [`Solution0143_ReorderList_Approach1.java`](./Solution0143_ReorderList_Approach1.java) · [`Solution0143_ReorderList_Approach2.java`](./Solution0143_ReorderList_Approach2.java) · [`Solution0143_ReorderList_Approach3.java`](./Solution0143_ReorderList_Approach3.java) | [Open Problem](https://leetcode.com/problems/reorder-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the head of a singly linked-list. The list can be represented as:
    
    
    L_0 → L_1 → … → L_n - 1 → L_n
    

_Reorder the list to be on the following form:_
    
    
    L_0 → L_n → L_1 → L_n - 1 → L_2 → L_n - 2 → …
    

You may not modify the values in the list's nodes. Only nodes themselves may be changed.

**Example 1:**

![](./images/lc_0143_reorder_list_img1.jpg)
    
    
    **Input:** head = [1,2,3,4]
    **Output:** [1,4,2,3]
    

**Example 2:**

![](./images/lc_0143_reorder_list_img2.jpg)
    
    
    **Input:** head = [1,2,3,4,5]
    **Output:** [1,5,2,4,3]
    

**Constraints:**

  * The number of nodes in the list is in the range `[1, 5 * 10^4]`.
  * `1 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】3 steps to solve the question — [`Solution0143_ReorderList_Approach1.java`](./Solution0143_ReorderList_Approach1.java)

#### 📝 Explanation

Reordering a linked list can be a challenging problem, but with the right approach, it becomes manageable. In this article, we’ll explain the theory behind solving this problem and provide a step-by-step explanation of the solution. We’ll also visualize the key steps for better understanding.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Problem Statement**

Given the head of a singly linked list, reorder the list in the following manner:

- The first element is followed by the last element.
- The second element is followed by the second-to-last element.
- And so on.

For example:

- Input: `1 → 2 → 3 → 4 → 5`
- Output: `1 → 5 → 2 → 4 → 3`

**Constraints**

1. You must solve the problem in-place (i.e., without using extra memory for another list).
2. The algorithm should run efficiently.

---

**Approach and Theory**

The solution can be broken down into three key steps:

**Step 1: Splitting the List into Two Halves**

Using the **two-pointer technique**, we can identify the middle of the list:

- `slow` moves one step at a time.
- `fast` moves two steps at a time.

When `fast` reaches the end, `slow` will be at the midpoint of the list.

Example:

- Input: `1 → 2 → 3 → 4 → 5`
- After splitting: `1 → 2 → 3` and `4 → 5`

**Step 2: Reversing the Second Half**

Next, we reverse the second half of the list. Starting from the node after `slow`, we use a standard iterative reversal process to reverse the pointers.

Example:

- Before reversing: `4 → 5`
- After reversing: `5 → 4`

**Step 3: Merging the Two Halves**

Finally, we merge the two halves alternately:

- Take a node from the first half, then a node from the reversed second half.
- Repeat until all nodes are merged.

Example:

- First half: `1 → 2 → 3`
- Reversed second half: `5 → 4`
- Merged: `1 → 5 → 2 → 4 → 3`

---

**Visual Explanation**

**Initial List**

**Step 1: Splitting the List**

1. Initialize `slow` and `fast` to the head of the list.
2. Move `slow` one step and `fast` two steps at a time.

List is split:

---

**Step 2: Reversing the Second Half**

Using an iterative reversal process:

- Start with `node = null` and `second = 4 → 5`.

1. Reverse 4:

2. Reverse 5:

Reversed second half:

---

**Step 3: Merging the Two Halves**

1. Initialize:
   - `first = 1 → 2 → 3`
   - `second = 5 → 4`

2. Merge nodes alternately:

   - Take `1` from `first` and `5` from `second`:

   - Take `2` from `first` and `4` from `second`:

   - Take `3` from `first` (second is now null):

---

---

**Complete Code**

---

**Complexity Analysis**

1. **Time Complexity**: $$O(n)$$
   - Finding the middle takes $$O(n)$$.
   - Reversing the second half takes $$O(n/2)$$.
   - Merging the two halves takes $$O(n)$$.

2. **Space Complexity**: $$O(1)$$
   - The algorithm uses constant extra space as it modifies the list in-place.

---

**Conclusion**

By splitting the list, reversing the second half, and merging the halves, we can reorder the list efficiently in $$O(n)$$ time and $$O(1)$$ space. This approach demonstrates the power of combining basic techniques like the two-pointer method and iterative reversal to solve seemingly complex problems.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

**⭐️ Related Video**

**206 Reverse Linked List**

_Explanation source: [original post](https://leetcode.com/problems/reorder-list/solutions/6750375/)_

```java
import java.util.*;

public class Solution0143_ReorderList_Approach1 {
    public void reorderList(ListNode head) {
        if (head == null) return;

        // Step 1: Find the middle of the list
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse the second half of the list
        ListNode second = slow.next;
        slow.next = null;
        ListNode node = null;

        while (second != null) {
            ListNode temp = second.next;
            second.next = node;
            node = second;
            second = temp;
        }

        // Step 3: Merge the two halves
        ListNode first = head;
        second = node;

        while (second != null) {
            ListNode temp1 = first.next, temp2 = second.next;
            first.next = second;
            second.next = temp1;
            first = temp1;
            second = temp2;
        }        
    }
}
```

### 💡 Approach 2: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript  — [`Solution0143_ReorderList_Approach2.java`](./Solution0143_ReorderList_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

We are given a linked list:

We need to reorder it as:

We are **not allowed to change node values**, only the links.

---

**Example**

After reordering:

---

**Another Example**

After reordering:

---

**⚙️ Approach**

The problem can be divided into **three simple steps**:

1️⃣ Find the middle of the linked list.

2️⃣ Reverse the second half.

3️⃣ Merge the two halves alternately.

---

**🔄 Step 1: Find the Middle**

**🔥 Key Idea**

Use Slow & Fast pointers.

When fast reaches the end,

---

**Example**

Split:

---

**🔄 Step 2: Reverse Second Half**

Reverse:

becomes

Now we have:

---

**🔄 Step 3: Merge Both Lists**

Now merge alternately.

Merge:

Done ✅

---

**📌 Step-by-Step Example**

**Find Middle**

---

**Reverse Second Half**

---

**Merge**

Final:

---

**⏱️ Complexity Analysis**

**Time Complexity**

- Find middle → O(n)
- Reverse second half → O(n)
- Merge lists → O(n)

Overall:

---

**Space Complexity**

Everything is done in-place.

---

**💻 Code**

---

**✅ Key Idea**

This gives an optimal **O(n) time and O(1) space solution**.

---

_Explanation source: [original post](https://leetcode.com/problems/reorder-list/solutions/8366743/)_

```java
import java.util.*;

public class Solution0143_ReorderList_Approach2 {

    public void reorderList(ListNode head) {

        if(head == null || head.next == null){
            return;
        }

        // Step 1: Find Middle

        ListNode slow = head;
        ListNode fast = head;

        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Split List

        ListNode second = slow.next;
        slow.next = null;

        // Step 3: Reverse Second Half

        ListNode prev = null;

        while(second != null){

            ListNode next = second.next;

            second.next = prev;

            prev = second;
            second = next;
        }

        second = prev;

        // Step 4: Merge Both Halves

        ListNode first = head;

        while(second != null){

            ListNode temp1 = first.next;
            ListNode temp2 = second.next;

            first.next = second;
            second.next = temp1;

            first = temp1;
            second = temp2;
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0143_ReorderList_Approach3.java`](./Solution0143_ReorderList_Approach3.java)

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
public class Solution0143_ReorderList_Approach3 {

    public void reorderList(ListNode head) {
        
        //Find middle of list using a slow and fast pointer approach
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        //Reverse the second half of the list using a tmp variable
        ListNode second = slow.next;
        ListNode prev = slow.next = null;
        while (second != null) {
            ListNode tmp = second.next;
            second.next = prev;
            prev = second;
            second = tmp;
        }

        //Re-assign the pointers to match the pattern
        ListNode first = head;
        second = prev;
        while (second != null) {
            ListNode tmp1 = first.next;
            ListNode tmp2 = second.next;
            first.next = second;
            second.next = tmp1;
            first = tmp1;
            second = tmp2;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0143_ReorderList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0143_reorder_list/java/Solution0143_ReorderList_Approach1Test.java)
- [`Solution0143_ReorderList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0143_reorder_list/java/Solution0143_ReorderList_Approach2Test.java)
- [`Solution0143_ReorderList_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0143_reorder_list/java/Solution0143_ReorderList_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
