<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #109 — Convert Sorted List to Binary Search Tree

### *Trees & Tries · Linked List, Divide and Conquer, Tree, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#109** | 🟡 Medium | Linked List, Divide and Conquer, Tree, Binary Search Tree, Binary Tree | [`Solution0109_ConvertSortedListToBinarySearchTree.java`](./Solution0109_ConvertSortedListToBinarySearchTree.java) | [Open Problem](https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a singly linked list where elements are sorted in **ascending order** , convert _it to a_** _height-balanced_** _binary search tree_.

**Example 1:**

![](./images/lc_0109_convert_sorted_list_to_binary_search_tree_img1.jpg)
    
    
    **Input:** head = [-10,-3,0,5,9]
    **Output:** [0,-3,9,-10,null,5]
    **Explanation:** One possible answer is [0,-3,9,-10,null,5], which represents the shown height balanced BST.
    

**Example 2:**
    
    
    **Input:** head = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in `head` is in the range `[0, 2 * 10^4]`.
  * `-10^5 <= Node.val <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% || Best Interview Approach 🔥 || Notes++ — [`Solution0109_ConvertSortedListToBinarySearchTree.java`](./Solution0109_ConvertSortedListToBinarySearchTree.java)

#### 📝 Explanation

**Intuition & Approach**

**Complexity**

_Explanation source: [original post](https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/solutions/6515817/)_

```java
import java.util.*;

public class Solution0109_ConvertSortedListToBinarySearchTree {
    public TreeNode sortedListToBST(ListNode head) {
        if(head==null) return null;
        if(head.next==null) return new TreeNode(head.val);
        ListNode slow=head,fast=head,slow_Prev=null;
        while(fast!=null && fast.next!=null){
            slow_Prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        TreeNode root = new TreeNode(slow.val);//Making A Root Node
        slow_Prev.next = null;//Braeking The Link For L1
        root.left = sortedListToBST(head);
        root.right = sortedListToBST(slow.next);
        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0109_ConvertSortedListToBinarySearchTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0109_convert_sorted_list_to_binary_search_tree/java/Solution0109_ConvertSortedListToBinarySearchTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
