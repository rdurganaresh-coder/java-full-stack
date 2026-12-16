<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #230 — Kth Smallest Element in a BST

### *Trees & Tries · Tree, Depth-First Search, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#230** | 🟡 Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | [`Solution0230_KthSmallestElementInABst_Approach1.java`](./Solution0230_KthSmallestElementInABst_Approach1.java) · [`Solution0230_KthSmallestElementInABst_Approach2.java`](./Solution0230_KthSmallestElementInABst_Approach2.java) | [Open Problem](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary search tree, and an integer `k`, return _the_ `k^th` _smallest value (**1-indexed**) of all the values of the nodes in the tree_.

**Example 1:**

![](./images/lc_0230_kth_smallest_element_in_a_bst_img1.jpg)
    
    
    **Input:** root = [3,1,4,null,2], k = 1
    **Output:** 1
    

**Example 2:**

![](./images/lc_0230_kth_smallest_element_in_a_bst_img2.jpg)
    
    
    **Input:** root = [5,3,6,2,4,null,null,1], k = 3
    **Output:** 3
    

**Constraints:**

  * The number of nodes in the tree is `n`.
  * `1 <= k <= n <= 10^4`
  * `0 <= Node.val <= 10^4`



**Follow up:** If the BST is modified often (i.e., we can do insert and delete operations) and you need to find the kth smallest frequently, how would you optimize?

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 100%🔥] | Easiest Explanation and Code🚀 | Java, Python, C++, JavaScript — [`Solution0230_KthSmallestElementInABst_Approach1.java`](./Solution0230_KthSmallestElementInABst_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

Inorder traversal of a Binary Search Tree (BST) yields elements in **sorted ascending order**.
So, the **k-th element** in this traversal is the **k-th smallest** element.

---

**🛠️ Approach**

- Use recursive **inorder traversal**.
- Maintain a counter to track visited nodes.
- Return the node when the counter reaches `k`.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(H + k)$$ — H = height of tree (best case early stop)
- **Space Complexity:** $$O(H)$$ — due to recursion stack

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/kth-smallest-element-in-a-bst/solutions/6910664/)_

```java
import java.util.*;

public class Solution0230_KthSmallestElementInABst_Approach1 {
    int count = 0;
    TreeNode result = null;

    public int kthSmallest(TreeNode root, int k) {
        helper(root, k);
        return result.val;
    }

    private void helper(TreeNode node, int k) {
        if (node == null) return;

        helper(node.left, k);       // Traverse left
        count++;                    // Visit current
        if (count == k) {
            result = node;
            return;
        }
        helper(node.right, k);      // Traverse right
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0230_KthSmallestElementInABst_Approach2.java`](./Solution0230_KthSmallestElementInABst_Approach2.java)

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
public class Solution0230_KthSmallestElementInABst_Approach2 {

    public int kthSmallest(TreeNode root, int k) {
        List<Integer> list = new ArrayList<>();
        inorder(root, list);
        return list.get(k - 1);
    }

    private void inorder(TreeNode root, List<Integer> list) {
        if (root == null) return;

        inorder(root.left, list);
        list.add(root.val);
        inorder(root.right, list);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0230_KthSmallestElementInABst_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0230_kth_smallest_element_in_a_bst/java/Solution0230_KthSmallestElementInABst_Approach1Test.java)
- [`Solution0230_KthSmallestElementInABst_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0230_kth_smallest_element_in_a_bst/java/Solution0230_KthSmallestElementInABst_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
