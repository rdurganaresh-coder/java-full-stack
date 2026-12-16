<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #235 — Lowest Common Ancestor of a Binary Search Tree

### *Trees & Tries · Tree, Depth-First Search, Binary Search Tree, Binary Tree, Binary Lifting, Lowest Common Ancestor*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#235** | 🟡 Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree, Binary Lifting, Lowest Common Ancestor | [`Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach1.java`](./Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach1.java) · [`Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach2.java`](./Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary search tree (BST), find the lowest common ancestor (LCA) node of two given nodes in the BST.

According to the [definition of LCA on Wikipedia](https://en.wikipedia.org/wiki/Lowest_common_ancestor): “The lowest common ancestor is defined between two nodes `p` and `q` as the lowest node in `T` that has both `p` and `q` as descendants (where we allow **a node to be a descendant of itself**).”

**Example 1:**

![](./images/lc_0235_lowest_common_ancestor_of_a_binary_search_tree_img1.png)
    
    
    **Input:** root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8
    **Output:** 6
    **Explanation:** The LCA of nodes 2 and 8 is 6.
    

**Example 2:**

![](./images/lc_0235_lowest_common_ancestor_of_a_binary_search_tree_img2.png)
    
    
    **Input:** root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 4
    **Output:** 2
    **Explanation:** The LCA of nodes 2 and 4 is 2, since a node can be a descendant of itself according to the LCA definition.
    

**Example 3:**
    
    
    **Input:** root = [2,1], p = 2, q = 1
    **Output:** 2
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 10^5]`.
  * `-10^9 <= Node.val <= 10^9`
  * All `Node.val` are **unique**.
  * `p != q`
  * `p` and `q` will exist in the BST.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】All you have to do is just to understand Binary Search Tree — [`Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach1.java`](./Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach1.java)

#### 📝 Explanation

**Intuition**

Understaing Binary Search Tree

---

**Solution Video**

**I explain the topic while drawing, so I believe the video is very easy to follow.**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

This question is not difficult if you understand the binary search tree data structure. In a binary search tree, nodes with values smaller than the parent node are gathered on the left, while nodes with larger values are gathered on the right.

In other words, if both p and q are smaller than the parent, you move to the left. If both p and q are larger than the parent, you move to the right. At some point, if only one of the nodes is larger, that will be the lowest common ancestor.

The conditions can be summarized as follows:

---

**Complexity**

- Time complexity: $$O(h)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Bonus**

If you want to simplify the codes above.

---

Thank you for reading my post.

⭐️ Binarh Search Tree question

_Explanation source: [original post](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/solutions/6750689/)_

```java
import java.util.*;

public class Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach1 {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        while (root != null) {
            if (p.val > root.val && q.val > root.val) {
                root = root.right;
            } else if (p.val < root.val && q.val < root.val) {
                root = root.left;
            } else {
                return root;
            }
        }
        return null;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach2.java`](./Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach2.java)

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

public class Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach2 {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return null;
        }

        if (p.val == root.val || q.val == root.val) {
            return root;
        }

        if (p.val < root.val && q.val < root.val) {
            return lowestCommonAncestor(root.left, p, q);
        }
        
        if (p.val > root.val && q.val > root.val) {
            return lowestCommonAncestor(root.right, p, q);
        } 
        
        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0235_lowest_common_ancestor_of_a_binary_search_tree/java/Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach1Test.java)
- [`Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0235_lowest_common_ancestor_of_a_binary_search_tree/java/Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
