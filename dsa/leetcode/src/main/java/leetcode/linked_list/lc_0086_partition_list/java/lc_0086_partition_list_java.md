<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #86 — Partition List

### *Linked Lists · Linked List, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#86** | 🟡 Medium | Linked List, Two Pointers | [`Solution0086_PartitionList_Approach1.java`](./Solution0086_PartitionList_Approach1.java) · [`Solution0086_PartitionList_Approach2.java`](./Solution0086_PartitionList_Approach2.java) | [Open Problem](https://leetcode.com/problems/partition-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a linked list and a value `x`, partition it such that all nodes **less than** `x` come before nodes **greater than or equal** to `x`.

You should **preserve** the original relative order of the nodes in each of the two partitions.

**Example 1:**

![](./images/lc_0086_partition_list_img1.jpg)
    
    
    **Input:** head = [1,4,3,2,5,2], x = 3
    **Output:** [1,2,2,4,3,5]
    

**Example 2:**
    
    
    **Input:** head = [2,1], x = 2
    **Output:** [1,2]
    

**Constraints:**

  * The number of nodes in the list is in the range `[0, 200]`.
  * `-100 <= Node.val <= 100`
  * `-200 <= x <= 200`

---

## ☕ Java Solutions

### 💡 Approach 1: Video Solution — [`Solution0086_PartitionList_Approach1.java`](./Solution0086_PartitionList_Approach1.java)

#### 📝 Explanation

**Intuition**

Create a small list and a big list.

---

**Solution Video**

**Please upvote for this article.**

**Subscribe to my channel from here. I have 245 videos as of August 15th**

---

**Approach**

This is based on Python. Other might be different a bit.

1. **Initialization**:
   - Initialize two dummy nodes: `slist` and `blist`. These will serve as the heads of two separate lists, one for values less than `x` and the other for values greater than or equal to `x`.
   - Initialize two pointers `small` and `big` that initially point to the dummy nodes `slist` and `blist`, respectively.

2. **Traversing the Linked List**:
   - Start traversing the input linked list `head`.
   - In each iteration:
     - Check if the value of the current node `head.val` is less than `x`.
       - If true:
         - Connect the current node to the `small.next` and then move the `small` pointer to the newly added node. This effectively appends the current node to the smaller values list.
       - If false:
         - Connect the current node to the `big.next` and then move the `big` pointer to the newly added node. This effectively appends the current node to the larger values list.

3. **Finishing the Partition**:
   - Once the traversal is complete, the smaller values list ends with the last node appended to it (pointed to by the `small` pointer), and the larger values list ends with the last node appended to it (pointed to by the `big` pointer).

4. **Connecting Lists**:
   - Connect the tail of the smaller values list (`small.next`) to the head of the larger values list (`blist.next`), effectively merging the two lists.

5. **Finalizing the Larger Values List**:
   - Since the larger values list is now connected to the smaller values list, set the `next` pointer of the last node in the larger values list to `None` to prevent any potential circular references in the linked list.

6. **Returning the Result**:
   - Return the `next` node of the `slist` dummy node, which represents the head of the modified linked list where values less than `x` are on one side and values greater than or equal to `x` are on the other side.

The algorithm efficiently partitions the original linked list into two parts based on the given value `x`. Nodes with values less than `x` are placed on one side, and nodes with values greater than or equal to `x` are placed on the other side, maintaining the relative order of the nodes within each group. The algorithm uses two dummy nodes and two pointers to create and manage the partitioned lists.

**Complexity**

- Time complexity: O(n)
The code iterates through the entire linked list once to partition the nodes into two separate lists based on the value of x.

- Space complexity: O(1)
The code uses a constant amount of extra space for the two dummy nodes slist and blist, as well as for the small and big pointers. The additional space used does not scale with the input size (linked list length) but remains constant throughout the execution.

**Thank you for reading. Please upvote the article and don't forget to subscribe to my youtube channel!**

_Explanation source: [original post](https://leetcode.com/problems/partition-list/solutions/6750680/)_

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
public class Solution0086_PartitionList_Approach1 {
    public ListNode partition(ListNode head, int x) {
        ListNode slist = new ListNode();
        ListNode blist = new ListNode();
        ListNode small = slist;
        ListNode big = blist;

        while (head != null) {
            if (head.val < x) {
                small.next = head;
                small = small.next;
            } else {
                big.next = head;
                big = big.next;
            }

            head = head.next;
        }

        small.next = blist.next;
        big.next = null;

        return slist.next;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0086_PartitionList_Approach2.java`](./Solution0086_PartitionList_Approach2.java)

```java
import java.util.*;

public class Solution0086_PartitionList_Approach2 {
    public ListNode partition(ListNode head, int x) {
        ListNode head1 = new ListNode(); // will store node.value < x
        ListNode head2 = new ListNode(); // will store node.value >= x

        ListNode tail1 = head1, tail2 = head2, curr = head;

        while (curr != null) {
            if (curr.val < x) {
                tail1.next = curr;
                tail1 = tail1.next;
            } else {
                tail2.next = curr;
                tail2 = tail2.next;
            }
            curr = curr.next;
        }
        // at this point the two lists are not connected the way we want them to
        // we'll need to connect the list with values<x to list with values >= x
        // also the last node (tail2) is currently pointing to some random node but it
        // should point to null
        tail1.next = head2.next;
        tail2.next = null;
        return head1.next;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0086_PartitionList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0086_partition_list/java/Solution0086_PartitionList_Approach1Test.java)
- [`Solution0086_PartitionList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0086_partition_list/java/Solution0086_PartitionList_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
