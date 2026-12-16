<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #83 — Remove Duplicates from Sorted List

### *Linked Lists · Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#83** | 🟢 Easy | Linked List | [`Solution0083_RemoveDuplicatesFromSortedList_Approach1.java`](./Solution0083_RemoveDuplicatesFromSortedList_Approach1.java) · [`Solution0083_RemoveDuplicatesFromSortedList_Approach2.java`](./Solution0083_RemoveDuplicatesFromSortedList_Approach2.java) | [Open Problem](https://leetcode.com/problems/remove-duplicates-from-sorted-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a sorted linked list, _delete all duplicates such that each element appears only once_. Return _the linked list**sorted** as well_.

**Example 1:**

![](./images/lc_0083_remove_duplicates_from_sorted_list_img1.jpg)
    
    
    **Input:** head = [1,1,2]
    **Output:** [1,2]
    

**Example 2:**

![](./images/lc_0083_remove_duplicates_from_sorted_list_img2.jpg)
    
    
    **Input:** head = [1,1,2,3,3]
    **Output:** [1,2,3]
    

**Constraints:**

  * The number of nodes in the list is in the range `[0, 300]`.
  * `-100 <= Node.val <= 100`
  * The list is guaranteed to be **sorted** in ascending order.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Explain important points — [`Solution0083_RemoveDuplicatesFromSortedList_Approach1.java`](./Solution0083_RemoveDuplicatesFromSortedList_Approach1.java)

#### 📝 Explanation

**Intuition**

Remove next duplicate node.

---

**Solution Video Link**

**[⭐️ 83. Remove Duplicates from Sorted List](https://youtu.be/uyd5vc0TZmA)**

Thank you for your support!

---

**Approach**

Let's think about this example.

That is very simple. All we have to do is just to remove next duplicate node then connect current node with next next node.

---

⭐️ Points

Connect a current node with next next node when we found duplicate values.

One more important thing is that **we don't move head pointer to next when we found a duplicate value.**

Why?

Look at this example.

In this case we have a duplicate `1` and `1`, so remove `1`(= second `1`). Then move head pointer to next

We still have duplicate `1` and `1`. But it's hard to remove `1` because we are now at second `1`.

That's why it's good idea to stay at the same place when we found a duplicate value.

We found duplicate, so

---

Next difficulty is that **we want to return whole non duplicate list but head pointer is pointing at the last node.**

How can we deal with the problem?

My strategy is to copy head pointer to another variable. Let's say `res` before we iterate through the input list.

Let's see one by one.

Found a duplicate value at the next node. Remove it.

Next no duplicate (1 vs 2). Move head pointer to next.

Again found a duplicate value. Just remove it. We don't move the head pointer to next.

Next, `2 vs 3`. They are different, so move head pointer to next.

Then finish iteration. Now we have to return whole non duplicate list, luckily we have `res` pointing at the first node.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Initialization**:

    - The function takes the `head` of a sorted linked list as input.
    - It initializes a variable `res` to keep track of the head of the modified list.

2. **Traverse the Linked List**:

    - The function uses a `while` loop to traverse the linked list.
    - The loop continues as long as `head` and `head.next` are not `None`.

3. **Check for Duplicates**:

    - Inside the loop, it checks if the current node's value (`head.val`) is equal to the next node's value (`head.next.val`).

4. **Remove Duplicates**:

    - If the values are equal, it means there is a duplicate.
    - The `next` pointer of the current node is updated to skip the next node and point to the node after the next (`head.next.next`).

5. **Move to the Next Node**:

    - If the values are not equal, the function moves the `head` pointer to the next node.

6. **Return the Result**:

    - After the loop completes, the function returns `res`, which points to the head of the modified linked list with duplicates removed.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicates-from-sorted-list/solutions/5810798/)_

```java
import java.util.*;

public class Solution0083_RemoveDuplicatesFromSortedList_Approach1 {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode res = head;

        while (head != null && head.next != null) {
            if (head.val == head.next.val) {
                head.next = head.next.next;
            } else {
                head = head.next;
            }
        }

        return res;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0083_RemoveDuplicatesFromSortedList_Approach2.java`](./Solution0083_RemoveDuplicatesFromSortedList_Approach2.java)

```java
import java.util.*;

//Three pointer approach that we use in in-place reversal of linked list.

public class Solution0083_RemoveDuplicatesFromSortedList_Approach2 {

    public ListNode deleteDuplicates(ListNode head) {
        ListNode p = null;
        ListNode q = null;
        ListNode r = head;
        while (r != null) {
            if (q != null && q.val == r.val) {
                r = r.next;
                q.next = r;
            } else {
                p = q;
                q = r;
                r = r.next;
            }
        }
        return head;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0083_RemoveDuplicatesFromSortedList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0083_remove_duplicates_from_sorted_list/java/Solution0083_RemoveDuplicatesFromSortedList_Approach1Test.java)
- [`Solution0083_RemoveDuplicatesFromSortedList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0083_remove_duplicates_from_sorted_list/java/Solution0083_RemoveDuplicatesFromSortedList_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
