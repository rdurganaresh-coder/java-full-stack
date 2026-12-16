<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #21 — Merge Two Sorted Lists

### *Linked Lists · Linked List, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#21** | 🟢 Easy | Linked List, Recursion | [`Solution0021_MergeTwoSortedLists_Approach1.java`](./Solution0021_MergeTwoSortedLists_Approach1.java) · [`Solution0021_MergeTwoSortedLists_Approach2.java`](./Solution0021_MergeTwoSortedLists_Approach2.java) | [Open Problem](https://leetcode.com/problems/merge-two-sorted-lists/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the heads of two sorted linked lists `list1` and `list2`.

Merge the two lists into one **sorted** list. The merged list must contain all the original nodes, with their links rearranged so that the values are in non-decreasing order.

Return _the head of the merged linked list_.

**Example 1:**

![](./images/lc_0021_merge_two_sorted_lists_img1.jpg)
    
    
    **Input:** list1 = [1,2,4], list2 = [1,3,4]
    **Output:** [1,1,2,3,4,4]
    

**Example 2:**
    
    
    **Input:** list1 = [], list2 = []
    **Output:** []
    

**Example 3:**
    
    
    **Input:** list1 = [], list2 = [0]
    **Output:** [0]
    

**Constraints:**

  * The number of nodes in both lists is in the range `[0, 50]`.
  * `-100 <= Node.val <= 100`
  * Both `list1` and `list2` are sorted in **non-decreasing** order.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Using dummy pointer and recursion solution as a bonus — [`Solution0021_MergeTwoSortedLists_Approach1.java`](./Solution0021_MergeTwoSortedLists_Approach1.java)

#### 📝 Explanation

**Intuition**

Using dummpy pointer

---

**Solution Video Link**

**[⭐️ 21. Merge Two Sorted Lists video is available from here](https://youtu.be/eaRfv5VY7sI)**

**You can understand my solution with visialization and I have more +450 videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

Just compare two values from `list 1` and `list 2`, then take the small value and create a new list.

But problem is that we can't return "the head of the merged linked list". So my strategy is to use dummy pointer which is always pointing to head node as a next node.

I visualized the solution in the video. Please check it out!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

**Complexity**

- Time complexity: $$O(m + n)$$
`m` is length of `list1` and `n` is length of `list2`

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Initialize variables:**
    - We create a dummy node to serve as the starting point of the merged list.
    - We initialize a pointer `cur` to keep track of the current node in the merged list, initially pointing to the dummy node.

2. **Merge the lists:**
    - We iterate through both lists until either `list1` or `list2` becomes None.
    - At each iteration, we compare the values of the current nodes of `list1` and `list2`.
    - If the value of the current node in `list1` is greater than that of `list2`, we append the current node of `list2` to the merged list and move `list2` pointer to the next node.
    - Otherwise, we append the current node of `list1` to the merged list and move `list1` pointer to the next node.

3. **Append remaining nodes:**
    - After the loop, if there are remaining nodes in either `list1` or `list2`, we append them to the end of the merged list.

4. **Return the merged list:**
    - We return the next node after the dummy node, which is the head of the merged list.

This algorithm effectively merges two sorted lists into one sorted list by splicing together their nodes.

---

**Bonus**

These are bonus codes with recursion.

---

**⭐️ Subscribe URL**

---

**Next Question**

**[⭐️ 26. Remove Duplicates from Sorted Array](https://youtu.be/_uwQgr5GlTM)**

**[](https://youtu.be/_uwQgr5GlTM)**

_Explanation source: [original post](https://leetcode.com/problems/merge-two-sorted-lists/solutions/6048156/)_

```java
import java.util.*;

public class Solution0021_MergeTwoSortedLists_Approach1 {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode();
        ListNode cur = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val > list2.val) {
                cur.next = list2;
                list2 = list2.next;
            } else {
                cur.next = list1;
                list1 = list1.next;
            }
            cur = cur.next;
        }

        cur.next = (list1 != null) ? list1 : list2;

        return dummy.next;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0021_MergeTwoSortedLists_Approach2.java`](./Solution0021_MergeTwoSortedLists_Approach2.java)

```java
import java.util.*;

package java;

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
public class Solution0021_MergeTwoSortedLists_Approach2 {

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        final ListNode root = new ListNode();
        ListNode prev = root;
        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                prev.next = list1;
                list1 = list1.next;
            } else {
                prev.next = list2;
                list2 = list2.next;
            }
            prev = prev.next;
        }
        prev.next = list1 != null ? list1 : list2;
        return root.next;
    }
}

// Solution using Recursion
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
class Solution {

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) return list2;
        if (list2 == null) return list1;

        if (list1.val < list2.val) {
            list1.next = mergeTwoLists(list1.next, list2);
            return list1;
        } else {
            list2.next = mergeTwoLists(list2.next, list1);
            return list2;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0021_MergeTwoSortedLists_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0021_merge_two_sorted_lists/java/Solution0021_MergeTwoSortedLists_Approach1Test.java)
- [`Solution0021_MergeTwoSortedLists_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0021_merge_two_sorted_lists/java/Solution0021_MergeTwoSortedLists_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
