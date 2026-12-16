<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #236 — Lowest Common Ancestor of a Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Binary Tree, Binary Lifting, Lowest Common Ancestor*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#236** | 🟡 Medium | Tree, Depth-First Search, Binary Tree, Binary Lifting, Lowest Common Ancestor | [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach1.java`](./Solution0236_LowestCommonAncestorOfABinaryTree_Approach1.java) · [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach2.java`](./Solution0236_LowestCommonAncestorOfABinaryTree_Approach2.java) · [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach3.java`](./Solution0236_LowestCommonAncestorOfABinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary tree, find the lowest common ancestor (LCA) of two given nodes in the tree.

According to the [definition of LCA on Wikipedia](https://en.wikipedia.org/wiki/Lowest_common_ancestor): “The lowest common ancestor is defined between two nodes `p` and `q` as the lowest node in `T` that has both `p` and `q` as descendants (where we allow **a node to be a descendant of itself**).”

**Example 1:**

![](./images/lc_0236_lowest_common_ancestor_of_a_binary_tree_img1.png)
    
    
    **Input:** root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
    **Output:** 3
    **Explanation:** The LCA of nodes 5 and 1 is 3.
    

**Example 2:**

![](./images/lc_0236_lowest_common_ancestor_of_a_binary_tree_img2.png)
    
    
    **Input:** root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 4
    **Output:** 5
    **Explanation:** The LCA of nodes 5 and 4 is 5, since a node can be a descendant of itself according to the LCA definition.
    

**Example 3:**
    
    
    **Input:** root = [1,2], p = 1, q = 2
    **Output:** 1
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 10^5]`.
  * `-10^9 <= Node.val <= 10^9`
  * All `Node.val` are **unique**.
  * `p != q`
  * `p` and `q` will exist in the tree.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】For everyone who doesn't understand how DFS works. — [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach1.java`](./Solution0236_LowestCommonAncestorOfABinaryTree_Approach1.java)

#### 📝 Explanation

**Intuition**

Using DFS.

---

**Solution Video**

**[⭐️ 236. Lowest Common Ancestor of a Binary Tree is available from here](https://youtu.be/qZAAgeZFZh0)**

Thank you for your support!

---

**Approach**

Since the LCA and target nodes are in a vertical path relationship, I think choosing DFS would be a good option.

We move left until node `6`.

node `6` is one of target nodes. We traverse all paths under node 6, so let's go back to left of node `5` with node `6`

We have right path from node `5`. Let's go.

- Why we go back to node `5` with node `4`?

 Because if we already found both target left and right(= `p` and `q`), current node(node `2`) is LCA. But we don't find them yet, so we return node of left or right if we have one of the nodes. In this case, we return node `4` to node `5`.

Now node `5` is lowest node in the tree and we found `p` and `q`. That means current node `5` is LCA for node `6` and node `4`.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
`n` is the number of nodes in the tree.

- Space complexity: $$O(h)$$
`h` is the height of the tree.

---

Thank you for reading my post.

**Similar question**

_Explanation source: [original post](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/solutions/6750643/)_

```java
import java.util.*;

public class Solution0236_LowestCommonAncestorOfABinaryTree_Approach1 {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) {
            return root;
        }

        return left != null ? left : right;        
    }
}
```

### 💡 Approach 2:  [Beats 100% 🔥] | Easiest Explanation and Code🚀| Java, Python, C++, JavaScript — [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach2.java`](./Solution0236_LowestCommonAncestorOfABinaryTree_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

The idea is to traverse the tree and find the node where both `p` and `q` split into different subtrees.
That node is the **Lowest Common Ancestor**.
We use postorder traversal to return the LCA once both sides have non-null results.

---

**🛠️ Approach**

- Base case: If `root` is `null`, return `null`.
- If `root` is equal to either `p` or `q`, return `root`.
- Recursively check left and right subtree.
  - If both return non-null, current node is the LCA.
  - If only one is non-null, propagate it upward.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(h)$$ (due to recursion stack)

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/solutions/6911440/)_

```java
import java.util.*;

public class Solution0236_LowestCommonAncestorOfABinaryTree_Approach2 {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) return null;
        if (root == p || root == q) return root;

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) return root;
        return left == null ? right : left;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach3.java`](./Solution0236_LowestCommonAncestorOfABinaryTree_Approach3.java)

```java
import java.util.*;

public class Solution0236_LowestCommonAncestorOfABinaryTree_Approach3 {

    public TreeNode lowestCommonAncestor(
        TreeNode root,
        TreeNode p,
        TreeNode q
    ) {
        if (root == null) return null;
        if ((root.val == p.val || root.val == q.val)) return root;
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) {
            return root;
        } else if (left != null) return left; else return right;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0236_lowest_common_ancestor_of_a_binary_tree/java/Solution0236_LowestCommonAncestorOfABinaryTree_Approach1Test.java)
- [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0236_lowest_common_ancestor_of_a_binary_tree/java/Solution0236_LowestCommonAncestorOfABinaryTree_Approach2Test.java)
- [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0236_lowest_common_ancestor_of_a_binary_tree/java/Solution0236_LowestCommonAncestorOfABinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
