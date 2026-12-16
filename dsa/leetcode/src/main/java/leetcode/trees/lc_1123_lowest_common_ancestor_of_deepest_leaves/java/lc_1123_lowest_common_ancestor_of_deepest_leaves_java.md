<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1123 — Lowest Common Ancestor of Deepest Leaves

### *Trees & Tries · Hash Table, Tree, Depth-First Search, Breadth-First Search, Binary Tree, Binary Lifting, Lowest Common Ancestor, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1123** | 🟡 Medium | Hash Table, Tree, Depth-First Search, Breadth-First Search, Binary Tree, Binary Lifting, Lowest Common Ancestor, DP on Trees | [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach1.java`](./Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach1.java) · [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2.java`](./Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2.java) · [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach3.java`](./Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach3.java) | [Open Problem](https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the lowest common ancestor of its deepest leaves_.

Recall that:

  * The node of a binary tree is a leaf if and only if it has no children
  * The depth of the root of the tree is `0`. if the depth of a node is `d`, the depth of each of its children is `d + 1`.
  * The lowest common ancestor of a set `S` of nodes, is the node `A` with the largest depth such that every node in `S` is in the subtree with root `A`.



**Example 1:**

![](./images/lc_1123_lowest_common_ancestor_of_deepest_leaves_img1.png)
    
    
    **Input:** root = [3,5,1,6,2,0,8,null,null,7,4]
    **Output:** [2,7,4]
    **Explanation:** We return the node with value 2, colored in yellow in the diagram.
    The nodes coloured in blue are the deepest leaf-nodes of the tree.
    Note that nodes 6, 0, and 8 are also leaf nodes, but the depth of them is 2, but the depth of nodes 7 and 4 is 3.

**Example 2:**
    
    
    **Input:** root = [1]
    **Output:** [1]
    **Explanation:** The root is the deepest node in the tree, and it's the lca of itself.
    

**Example 3:**
    
    
    **Input:** root = [0,1,3,null,2]
    **Output:** [2]
    **Explanation:** The deepest leaf node in the tree is 2, the lca of one node is itself.
    

**Constraints:**

  * The number of nodes in the tree will be in the range `[1, 1000]`.
  * `0 <= Node.val <= 1000`
  * The values of the nodes in the tree are **unique**.



**Note:** This question is the same as 865: <https://leetcode.com/problems/smallest-subtree-with-all-the-deepest-nodes/>

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach1.java`](./Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach1.java)

```java
import java.util.*;

public class Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach1 {

    public TreeNode lcaDeepestLeaves(TreeNode root) {
        return dfs(root).getKey();
    }

    private Pair<TreeNode, Integer> dfs(TreeNode root) {
        if (root == null) {
            return new Pair<>(null, 0);
        }

        Pair<TreeNode, Integer> left = dfs(root.left);
        Pair<TreeNode, Integer> right = dfs(root.right);

        if (left.getValue() > right.getValue()) {
            return new Pair<>(left.getKey(), left.getValue() + 1);
        }
        if (left.getValue() < right.getValue()) {
            return new Pair<>(right.getKey(), right.getValue() + 1);
        }
        return new Pair<>(root, left.getValue() + 1);
    }
}
```

### 💡 Approach 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2.java`](./Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2.java)

#### 📝 Explanation

----

---

**Intuition**

The idea is to find the **deepest leaves** of a binary tree and then compute their **lowest common ancestor (LCA)**. Since the deepest nodes may be in different subtrees, we need to compare the depth of left and right subtrees recursively.

**Approach**

We use a **recursive helper function** that returns two values for each subtree:
- The **maximum depth** of that subtree.
- The **LCA** of the deepest leaves found in that subtree.

**Algorithm**

1. Traverse the tree recursively.
2. At each node, compute the depth and LCA of the left and right subtrees.
3. If the depths are equal, the current node is the LCA.
4. Otherwise, return the LCA from the deeper subtree.
5. The final result is the LCA from the root node.

**Complexity**

- **Time complexity:** $$O(n)$$
  Every node is visited once in a post-order traversal.

- **Space complexity:** $$O(h)$$
  Where \( h \) is the height of the tree due to recursive call stack (worst case \( O(n) \) for skewed trees).

---

_Explanation source: [original post](https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/solutions/6613799/)_

```java
import java.util.*;

public class Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2 {
    class Result {
        int depth;
        TreeNode lca;
        Result(int depth, TreeNode lca) {
            this.depth = depth;
            this.lca = lca;
        }
    }

    public TreeNode lcaDeepestLeaves(TreeNode root) {
        return helper(root).lca;
    }

    private Result helper(TreeNode node) {
        if (node == null) return new Result(0, null);

        Result left = helper(node.left);
        Result right = helper(node.right);

        if (left.depth == right.depth) {
            return new Result(left.depth + 1, node);
        } else if (left.depth > right.depth) {
            return new Result(left.depth + 1, left.lca);
        } else {
            return new Result(right.depth + 1, right.lca);
        }
    }
}
```

### 💡 Approach 3: 🔥Beats 100% 🚀🔥|| Lowest Common Ancestor of Deepest Leaves 🌳 — [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach3.java`](./Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach3.java)

#### 📝 Explanation

**🌱 Intuition**

To find the **Lowest Common Ancestor (LCA)** of the deepest leaves in a binary tree, we need to identify the node from which all the deepest leaves descend. If the deepest nodes are on both sides of a node, that node becomes the LCA. If they're only on one side, the LCA lies deeper on that side.

---

**🧠 Approach**

We use a recursive Depth-First Search (DFS) approach. The helper function returns a pair:
- The **depth** of the subtree, and
- The **LCA** of the deepest leaves in that subtree.

For each node:
- Recursively get the depth and LCA from its left and right children.
- If both children have the same depth, the current node is the LCA.
- Otherwise, the deeper child subtree contains the LCA.

---

**📈 Complexity**

- **Time complexity:**
  $$O(n)$$
  We visit each node exactly once.

- **Space complexity:**
  $$O(h)$$
  Where *h* is the height of the tree, due to the recursion stack. In the worst case (completely unbalanced tree), it becomes $$O(n)$$.

---

_Explanation source: [original post](https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/solutions/6613197/)_

```java
import java.util.*;

public class Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach3 {
    TreeNode res;
    int maxDepth = -1;

    public TreeNode lcaDeepestLeaves(TreeNode root) {
        dfs(root, 0);
        return res;
    }

    private int dfs(TreeNode node, int depth) {
        if (node == null) {
            maxDepth = Math.max(maxDepth, depth);
            return depth;
        }

        int left = dfs(node.left, depth + 1);
        int right = dfs(node.right, depth + 1);
        if (left == right && left == maxDepth)
            res = node;
        return Math.max(left, right);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1123_lowest_common_ancestor_of_deepest_leaves/java/Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach1Test.java)
- [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1123_lowest_common_ancestor_of_deepest_leaves/java/Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2Test.java)
- [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1123_lowest_common_ancestor_of_deepest_leaves/java/Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
