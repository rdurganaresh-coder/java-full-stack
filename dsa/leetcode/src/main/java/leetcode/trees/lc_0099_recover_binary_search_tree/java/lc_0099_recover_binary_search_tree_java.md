<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #99 — Recover Binary Search Tree

### *Trees & Tries · Tree, Depth-First Search, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#99** | 🟡 Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | [`Solution0099_RecoverBinarySearchTree.java`](./Solution0099_RecoverBinarySearchTree.java) | [Open Problem](https://leetcode.com/problems/recover-binary-search-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary search tree (BST), where the values of **exactly** two nodes of the tree were swapped by mistake. _Recover the tree without changing its structure_.

**Example 1:**

![](./images/lc_0099_recover_binary_search_tree_img1.jpg)
    
    
    **Input:** root = [1,3,null,null,2]
    **Output:** [3,1,null,null,2]
    **Explanation:** 3 cannot be a left child of 1 because 3 > 1. Swapping 1 and 3 makes the BST valid.
    

**Example 2:**

![](./images/lc_0099_recover_binary_search_tree_img2.jpg)
    
    
    **Input:** root = [3,1,4,null,null,2]
    **Output:** [2,1,4,null,null,3]
    **Explanation:** 2 cannot be in the right subtree of 3 because 2 < 3. Swapping 2 and 3 makes the BST valid.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 1000]`.
  * `-2^31 <= Node.val <= 2^31 - 1`



**Follow up:** A solution using `O(n)` space is pretty straight-forward. Could you devise a constant `O(1)` space solution?

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 100% 🔥] | Beginner Friendly Explanation and Code🚀 | Java, Python, C++, JavaScript — [`Solution0099_RecoverBinarySearchTree.java`](./Solution0099_RecoverBinarySearchTree.java)

#### 📝 Explanation

**🧠 Intuition**

In a Binary Search Tree (BST), **inorder traversal** produces a **sorted sequence**.
If two nodes are swapped by mistake, the inorder traversal will show a violation of the increasing order.
We can detect these two nodes during inorder traversal and swap their values back to fix the BST.

---

**🛠️ Approach**

* Perform an inorder traversal of the tree.
* Track:

  * `prev` — the previously visited node.
  * `first` — the first node where violation occurs (`prev.val > curr.val`).
  * `second` — the node being visited at violation.
* There can be **one or two violations** depending on whether the swapped nodes are adjacent or not.
* After identifying both nodes, simply swap their values.

---

**📈 Complexity**

* **Time complexity:** \$O(n)\$ — Each node is visited once.
* **Space complexity:** \$O(h)\$ — Recursive stack space, where `h` is the height of the tree.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/recover-binary-search-tree/solutions/7021623/)_

```java
import java.util.*;

public class Solution0099_RecoverBinarySearchTree {
    TreeNode first;
    TreeNode second;
    TreeNode prev;

    public void recoverTree(TreeNode root) {
        helper(root);
        // Swap the values of the two misplaced nodes
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }

    void helper(TreeNode node) {
        if (node == null) return;

        // Traverse left subtree
        helper(node.left);

        // Detect swapped nodes
        if (prev != null && prev.val > node.val) {
            if (first == null) {
                first = prev;
            }
            second = node;
        }

        prev = node;

        // Traverse right subtree
        helper(node.right);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0099_RecoverBinarySearchTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0099_recover_binary_search_tree/java/Solution0099_RecoverBinarySearchTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
