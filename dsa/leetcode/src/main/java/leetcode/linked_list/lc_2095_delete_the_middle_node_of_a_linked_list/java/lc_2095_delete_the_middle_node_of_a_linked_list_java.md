<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #2095 — Delete the Middle Node of a Linked List

### *Linked Lists · Linked List, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2095** | 🟡 Medium | Linked List, Two Pointers | [`Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach1.java`](./Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach1.java) · [`Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach2.java`](./Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach2.java) | [Open Problem](https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `head` of a linked list. **Delete** the **middle node** , and return _the_ `head` _of the modified linked list_.

The **middle node** of a linked list of size `n` is the `⌊n / 2⌋^th` node from the **start** using **0-based indexing** , where `⌊x⌋` denotes the largest integer less than or equal to `x`.

  * For `n` = `1`, `2`, `3`, `4`, and `5`, the middle nodes are `0`, `1`, `1`, `2`, and `2`, respectively.



**Example 1:**

![](./images/lc_2095_delete_the_middle_node_of_a_linked_list_img1.png)
    
    
    **Input:** head = [1,3,4,7,1,2,6]
    **Output:** [1,3,4,1,2,6]
    **Explanation:**
    The above figure represents the given linked list. The indices of the nodes are written below.
    Since n = 7, node 3 with value 7 is the middle node, which is marked in red.
    We return the new list after removing this node. 
    

**Example 2:**

![](./images/lc_2095_delete_the_middle_node_of_a_linked_list_img2.png)
    
    
    **Input:** head = [1,2,3,4]
    **Output:** [1,2,4]
    **Explanation:**
    The above figure represents the given linked list.
    For n = 4, node 2 with value 3 is the middle node, which is marked in red.
    

**Example 3:**

![](./images/lc_2095_delete_the_middle_node_of_a_linked_list_img3.png)
    
    
    **Input:** head = [2,1]
    **Output:** [2]
    **Explanation:**
    The above figure represents the given linked list.
    For n = 2, node 1 with value 1 is the middle node, which is marked in red.
    Node 0 with value 2 is the only node remaining after removing node 1.

**Constraints:**

  * The number of nodes in the list is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% 🔥|| Smart Solution 😎|| Notes++ || Java,C++,Python || 2-Approaches — [`Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach1.java`](./Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The task is to delete the middle node of a singly linked list.
To achieve this efficiently, we use the slow and fast pointer approach:

    The slow pointer moves one step at a time.
    The fast pointer moves two steps at a time.
When the fast pointer reaches the end, the slow pointer will be at the middle node.
Once we find the middle node, we remove it by modifying the next pointer of the previous node.

**Approach**

<!-- Describe your approach to solving the problem. -->
Handle Edge Cases:

If the list is empty (head == null) or has only one node (head.next == null), return null (since there's no middle node to delete).
Use Two Pointers (Slow and Fast):

Initialize:
slow → starts at head, moves one step per iteration.
fast → starts at head, moves two steps per iteration.
prev → keeps track of the node before slow.
Find the Middle Node:

Traverse the list until fast reaches the end (null).
When fast is at the last node or null, slow will be at the middle node.
Delete the Middle Node:

prev.next = slow.next → removes the middle node from the list.
Return the Modified List.

**Complexity**

**NOTES**

_Explanation source: [original post](https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/solutions/6515498/)_

```java
import java.util.*;

public class Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach1 {
    public ListNode deleteMiddle(ListNode head) {
        if(head == null || head.next == null) return null;
        ListNode slow = head, fast = head.next.next;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next;
        return head;
    }
}
```

### 💡 Approach 2: Simple & Beginner Friendly || Two Pointer approach || Time O(n) Space O(1) — [`Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach2.java`](./Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. --> To find and delete the middle node, the idea is to use two pointers, slow and fast.
slow moves one step at a time, while fast moves two steps at a time.
By the time fast reaches the end of the list, slow will be at the middle node.

**Approach**

<!-- Describe your approach to solving the problem. -->The code is designed to remove the middle node from a singly linked list.

**Intuition:**
- To find and delete the middle node, the idea is to use two pointers, `slow` and `fast`.
- `slow` moves one step at a time, while `fast` moves two steps at a time.
- By the time `fast` reaches the end of the list, `slow` will be at the middle node.

**Approach:**
1. If the list has only one node, return `null` because there’s no middle to remove.
2. Initialize two pointers, `slow` (at the start) and `fast` (starting one step ahead).
3. Move `slow` one step and `fast` two steps in each iteration until `fast` reaches the end.
4. Once `fast` is near the end, `slow` will be pointing at the middle node.
5. Remove the middle node by updating `slow.next` to skip over the middle node.
6. Return the modified head of the list.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/solutions/6274447/)_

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
public class Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach2 {
    public ListNode deleteMiddle(ListNode head) {
        if(head.next == null){
            return null;
        }
        ListNode slow = head;
        ListNode fast = head.next;
        while(fast.next != null && fast.next.next != null){
           fast = fast.next.next;
           slow = slow.next;
        }
        slow.next = slow.next.next;
        return head;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2095_delete_the_middle_node_of_a_linked_list/java/Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach1Test.java)
- [`Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2095_delete_the_middle_node_of_a_linked_list/java/Solution2095_DeleteTheMiddleNodeOfALinkedList_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
