<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #814 — Binary Tree Pruning

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#814** | 🟡 Medium | Tree, Depth-First Search, Binary Tree | [`Solution0814_BinaryTreePruning.java`](./Solution0814_BinaryTreePruning.java) | [Open Problem](https://leetcode.com/problems/binary-tree-pruning/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the same tree where every subtree (of the given tree) not containing a_`1` _has been removed_.

A subtree of a node `node` is `node` plus every node that is a descendant of `node`.

**Example 1:**

![](./images/lc_0814_binary_tree_pruning_img1.png)
    
    
    **Input:** root = [1,null,0,0,1]
    **Output:** [1,null,0,null,1]
    **Explanation:** 
    Only the red nodes satisfy the property "every subtree not containing a 1".
    The diagram on the right represents the answer.
    

**Example 2:**

![](./images/lc_0814_binary_tree_pruning_img2.png)
    
    
    **Input:** root = [1,0,1,0,0,0,1]
    **Output:** [1,null,1,null,1]
    

**Example 3:**

![](./images/lc_0814_binary_tree_pruning_img3.png)
    
    
    **Input:** root = [1,1,0,1,1,0,1,0]
    **Output:** [1,1,0,1,1,null,1]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 200]`.
  * `Node.val` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: 🌴Binary Tree Pruning | Postorder DFS Explained with Visualization — [`Solution0814_BinaryTreePruning.java`](./Solution0814_BinaryTreePruning.java)

#### 📝 Explanation

**Intuition**

We need to remove every subtree that does not contain the value `1`. Using postorder DFS, we process the left and right subtrees before checking the current node.

If a node has value `0` and both its children are `null` after pruning, it can also be removed.

**Approach**

1. Use postorder DFS to recursively process the left and right subtrees first.
2. Update `root.left` and `root.right` with the pruned subtrees.
3. If the current node has value `0` and both children are `null`, return `null` to remove it.
4. Otherwise, return the current node.
5. The final tree contains only nodes that belong to a subtree containing at least one `1`.

**Complexity**

- **Time Complexity:** \(O(n)\), where \(n\) is the number of nodes, because each node is visited once.
- **Space Complexity:** \(O(h)\), where \(h\) is the height of the tree, due to the recursion stack. In the worst case, it is \(O(n)\).

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-pruning/solutions/8579084/)_

```java
import java.util.*;

public class Solution0814_BinaryTreePruning {
    public TreeNode pruneTree(TreeNode root) {
        if (root == null) return null;

        root.left = pruneTree(root.left);
        root.right = pruneTree(root.right);

        if (root.val == 0 &&
            root.left == null &&
            root.right == null) {
            return null;
        }

        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0814_BinaryTreePruningTest.java`](../../../../../../test/java/leetcode/trees/lc_0814_binary_tree_pruning/java/Solution0814_BinaryTreePruningTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
