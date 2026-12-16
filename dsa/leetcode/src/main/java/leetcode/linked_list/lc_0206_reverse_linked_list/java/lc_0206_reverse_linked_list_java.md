<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #206 — Reverse Linked List

### *Linked Lists · Linked List, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#206** | 🟢 Easy | Linked List, Recursion | [`Solution0206_ReverseLinkedList_Approach1.java`](./Solution0206_ReverseLinkedList_Approach1.java) · [`Solution0206_ReverseLinkedList_Approach2.java`](./Solution0206_ReverseLinkedList_Approach2.java) · [`Solution0206_ReverseLinkedList_Approach3.java`](./Solution0206_ReverseLinkedList_Approach3.java) | [Open Problem](https://leetcode.com/problems/reverse-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a singly linked list, reverse the list, and return _the reversed list_.

**Example 1:**

![](./images/lc_0206_reverse_linked_list_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5]
    **Output:** [5,4,3,2,1]
    

**Example 2:**

![](./images/lc_0206_reverse_linked_list_img2.jpg)
    
    
    **Input:** head = [1,2]
    **Output:** [2,1]
    

**Example 3:**
    
    
    **Input:** head = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the list is the range `[0, 5000]`.
  * `-5000 <= Node.val <= 5000`



**Follow up:** A linked list can be reversed either iteratively or recursively. Could you implement both?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Solution with visualization — [`Solution0206_ReverseLinkedList_Approach1.java`](./Solution0206_ReverseLinkedList_Approach1.java)

#### 📝 Explanation

**Intuition**

I think the easiest way to understand linked list should be drawing.

---

**Solution Video**

**[⭐️ 206. Reverse Linked List video is available from here](https://youtu.be/9TsQmdRAxT8)**

**You can understand my solution with visualization and I have more +450 videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

I think this is classic algorithm to reverse linked list, so you can use the same idea to other linked list problem.

First of all, we create a new node, let's say `node` initalized with `null`. In the end, this is a return value.

Let's see how it works.

First of all, we keep `head.next`. I'll explain why soon.

Next, in the end, we can return `3 → 2 → 1 → null`, so `1` will be the last node and next node of `1` should be `null`.

That's why we update `head.next` with `node` we initialized at first, so that we can disconnect the link between `node 1` and `node 2` and connect between `node 1` and `null`.

Next, we want node `1` for next node of node `2`, so update `node` we initalized with current `head`

At last, we want to update `head` but problem is **there is no connection between node 1 and node 2 right now.**

That's why `node` we initliazed at fist comes into play. Actually we have `node 2` with `temp`. Just update `head` with `temp`, so that we can move `head` to the next node(= `node 2`), even if we don't have connection between `node 1` and `node 2`.

Those are whole process to reverse linked list.

---

⭐️ Points

Step 1, keep `next node` of `head` with `temp`
Step 2, update `head.next` with `node` we initialized
Step 3, update `node` we initialized with `head`
Step 4, update `head` with `temp`

---

I'll speed up.

Step 1

Step 2

Step 3

Step 4

Again, Step 1

Step 2

Step 3

Step 4

Now, `head` is `null`, so we stop iteration. Look at `n` which is initliazed by us. `n` is now `node 3` and `node 3` should be the first node in reversed linked list.

All we have to do is just

From the node we return, linked list is should be `3 → 2 → 1 → null`. Looks good!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by step Algorithm**

1. **Initialization**:
   - We start by initializing a variable `node` to `None`. This variable will eventually become the new head of the reversed linked list.

2. **Traversal and Reversal**:
   - We enter a `while` loop where we iterate through each node of the original linked list, starting from the head (`head`).

   - Within the loop, we first store the next node of the current node (`head`) in a temporary variable `temp`. This is crucial because we will be modifying the `next` pointer of the current node, which will otherwise result in losing access to the next node.

   - Then, we update the `next` pointer of the current node (`head`) to point to the `node`, effectively reversing the direction of the pointer.

   - After updating the `next` pointer of the current node, we move the `node` pointer to the current node. This essentially builds the reversed linked list incrementally.

   - Finally, we move the `head` pointer to the next node (`temp`), effectively advancing to the next node in the original linked list.

3. **Termination**:
   - We continue this process until we have traversed the entire original linked list (`head` becomes `None`), at which point we exit the `while` loop.

4. **Return**:
   - We return the `node` pointer, which now points to the new head of the reversed linked list.

---

**Solution 2 - Recursive Solution**

I didn't realize there was a follow-up question when I solved this question, so here's the code for the recursive solution:

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**[⭐️ "141. Linked List Cycle" video is available from here](https://youtu.be/cBs5ko1ye4Q)**

_Explanation source: [original post](https://leetcode.com/problems/reverse-linked-list/solutions/6072712/)_

```java
import java.util.*;

public class Solution0206_ReverseLinkedList_Approach1 {
    public ListNode reverseList(ListNode head) {
        ListNode node = null;

        while (head != null) {
            ListNode temp = head.next;
            head.next = node;
            node = head;
            head = temp;
        }

        return node;        
    }
}
```

### 💡 Approach 2: Step By Step Explained with Images. Easiest to understand. Java, C++, Python, JavaScript, Go Codes — [`Solution0206_ReverseLinkedList_Approach2.java`](./Solution0206_ReverseLinkedList_Approach2.java)

#### 📝 Explanation

**Intuition**

This is a basic linked list reversal algorithm. Can be used in various other problems so just understand this one and memorize it.

**Approach**

**Complexity**

- Time complexity:
The time complexity of this solution is $$O(n)$$, because we reversed the linked list in a single pass, where 𝑛 n is the number of nodes in a linked list.

- Space complexity:
The space complexity of this solution is $$O(1)$$, because no extra memory is used.

**Algorithm / Pseudo Code**

**Commented Java Code**

**Un-Commented Java Code**

**Recursive Solution**

**A single upvote is all it takes :)**

---------------------------------------------------------------------

_Explanation source: [original post](https://leetcode.com/problems/reverse-linked-list/solutions/5612752/)_

```java
import java.util.*;

public class Solution0206_ReverseLinkedList_Approach2 {
    public ListNode reverseList(ListNode head) {
        // We start with three pointers:
        // 1. prev: This will keep track of the previous node we processed (starts as null).
        // 2. next: This will keep track of the next node to process.
        // 3. curr: This is the current node we are processing (starts as the head of the list).
        ListNode prev = null;
        ListNode next = null;
        ListNode curr = head;

        // We loop through the linked list until we reach the end (when curr is null).
        while (curr != null) {
            // Store the next node in the list. We need to do this because we will change the current node's next pointer.
            next = curr.next;

            // Reverse the link. Instead of pointing to the next node, the current node now points to the previous node.
            curr.next = prev;

            // Move the previous pointer to the current node (since the current node is now processed).
            prev = curr;

            // Move the current pointer to the next node (to continue processing the rest of the list).
            curr = next;
        }

        // When we've processed all nodes, the prev pointer will be at the new head of the reversed list.
        return prev;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0206_ReverseLinkedList_Approach3.java`](./Solution0206_ReverseLinkedList_Approach3.java)

```java
import java.util.*;

//Use three pointers and so you can change the next of the mid to the first one without losing the track of the original left.
//Iterative version
public class Solution0206_ReverseLinkedList_Approach3 {

    public ListNode reverseList(ListNode head) {
        ListNode current = head;
        ListNode previous = null;
        ListNode nextCurrent = null;
    
        while (current != null) {
            nextCurrent = current.next;
            current.next = previous;
            previous = current;
            current = nextCurrent;
        }

        return previous;
    }
}

//Recursive version
class Solution {

    public ListNode reverseList(ListNode head) {
        return rev(head, null);
    }

    public ListNode rev(ListNode node, ListNode pre) {
        if (node == null) return pre;
        ListNode temp = node.next;
        node.next = pre;
        return rev(temp, node);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0206_ReverseLinkedList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0206_reverse_linked_list/java/Solution0206_ReverseLinkedList_Approach1Test.java)
- [`Solution0206_ReverseLinkedList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0206_reverse_linked_list/java/Solution0206_ReverseLinkedList_Approach2Test.java)
- [`Solution0206_ReverseLinkedList_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0206_reverse_linked_list/java/Solution0206_ReverseLinkedList_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
