<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #889 — Construct Binary Tree from Preorder and Postorder Traversal

### *Trees & Tries · Array, Hash Table, Divide and Conquer, Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#889** | 🟡 Medium | Array, Hash Table, Divide and Conquer, Tree, Binary Tree | [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach1.java`](./Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach1.java) · [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach2.java`](./Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach2.java) · [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach3.java`](./Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach3.java) | [Open Problem](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-postorder-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integer arrays, `preorder` and `postorder` where `preorder` is the preorder traversal of a binary tree of **distinct** values and `postorder` is the postorder traversal of the same tree, reconstruct and return _the binary tree_.

If there exist multiple answers, you can **return any** of them.

**Example 1:**

![](./images/lc_0889_construct_binary_tree_from_preorder_and_postorder_traversal_img1.jpg)
    
    
    **Input:** preorder = [1,2,4,5,3,6,7], postorder = [4,5,2,6,7,3,1]
    **Output:** [1,2,3,4,5,6,7]
    

**Example 2:**
    
    
    **Input:** preorder = [1], postorder = [1]
    **Output:** [1]
    

**Constraints:**

  * `1 <= preorder.length <= 30`
  * `1 <= preorder[i] <= preorder.length`
  * All the values of `preorder` are **unique**.
  * `postorder.length == preorder.length`
  * `1 <= postorder[i] <= postorder.length`
  * All the values of `postorder` are **unique**.
  * It is guaranteed that `preorder` and `postorder` are the preorder traversal and postorder traversal of the same binary tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach1.java`](./Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Youtube**

**🚀 **Beats 100% | Construct Binary Tree from Preorder and Postorder Traversal | DFS Solution 🌳**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

We are given **two traversal arrays** of a binary tree:

- **Preorder Traversal** → `Root → Left → Right`
- **Postorder Traversal** → `Left → Right → Root`

We need to **reconstruct the original binary tree** from these traversals.
Since **multiple valid trees may exist**, we can return **any** of them.

**Example**

**Input**

**Output**

---
**🚀 Approach Overview**

**🔹 **Why is this problem tricky?**

- We **don’t have an inorder traversal**, which is usually required for unique reconstruction.
- The same preorder & postorder arrays can represent **multiple valid trees**.

**🔹 **Key Idea**

1. The **first element** of `preorder` is always the **root**.
2. The **second element** of `preorder` is the **left child** of the root.
3. Find this left child in `postorder` to determine the **left and right subtree boundaries**.
4. Recursively build the left and right subtrees.

---
**💡 Why This Approach?**

✔ **Utilizes both preorder and postorder efficiently**
✔ **O(N) time complexity using recursion**
✔ **No need for additional data structures**
✔ **Elegant and simple recursive approach**

---
**⏳ Complexity Analysis**

- **Time Complexity:** `O(N)` → Each node is processed once.
- **Space Complexity:** `O(N)` → Recursion stack for tree construction.

---
**📝 Code Implementation**

**🔵 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python3 Solution**

---

**🔴 JavaScript Solution**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**🚀 Key Takeaways**

✅ **Preorder helps in picking root nodes**
✅ **Postorder helps in defining left/right subtree boundaries**
✅ **Recursive approach constructs the tree efficiently in O(N)**
✅ **No extra data structures needed for mapping indices**

🔥 **Challenge:** Try reconstructing the tree for different **preorder/postorder** inputs and share your results in the comments!

Let’s discuss and optimize together! 🚀🔥

_Explanation source: [original post](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-postorder-traversal/solutions/6458109/)_

```java
import java.util.*;

public class Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach1 {

    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        int numOfNodes = preorder.length;
        return constructTree(0, numOfNodes - 1, 0, preorder, postorder);
    }

    // Helper function to construct the tree recursively
    private TreeNode constructTree(
        int preStart,
        int preEnd,
        int postStart,
        int[] preorder,
        int[] postorder
    ) {
        // Base case: If there are no nodes to process, return null
        if (preStart > preEnd) return null;

        // Base case: If only one node is left, return that node
        if (preStart == preEnd) {
            return new TreeNode(preorder[preStart]);
        }

        // The left child root in preorder traversal (next element after root)
        int leftRoot = preorder[preStart + 1];

        // Calculate the number of nodes in the left subtree by searching in postorder
        int numOfNodesInLeft = 1;
        while (postorder[postStart + numOfNodesInLeft - 1] != leftRoot) {
            numOfNodesInLeft++;
        }

        TreeNode root = new TreeNode(preorder[preStart]);

        // Recursively construct the left subtree
        root.left = constructTree(
            preStart + 1,
            preStart + numOfNodesInLeft,
            postStart,
            preorder,
            postorder
        );

        // Recursively construct the right subtree
        root.right = constructTree(
            preStart + numOfNodesInLeft + 1,
            preEnd,
            postStart + numOfNodesInLeft,
            preorder,
            postorder
        );

        return root;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach2.java`](./Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach2.java)

```java
import java.util.*;

public class Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach2 {

    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        int numOfNodes = preorder.length;

        // Create the index array for `postorder`
        int[] indexInPostOrder = new int[numOfNodes + 1];
        for (int index = 0; index < numOfNodes; index++) {
            // Store the index of the current element
            indexInPostOrder[postorder[index]] = index;
        }

        return constructTree(0, numOfNodes - 1, 0, preorder, indexInPostOrder);
    }

    // Helper function to construct the tree recursively
    private TreeNode constructTree(
        int preStart,
        int preEnd,
        int postStart,
        int[] preorder,
        int[] indexInPostOrder
    ) {
        // Base case: If there are no nodes to process, return null
        if (preStart > preEnd) return null;

        // Base case: If only one node is left, return that node
        if (preStart == preEnd) {
            return new TreeNode(preorder[preStart]);
        }

        // The left child root in preorder traversal (next element after root)
        int leftRoot = preorder[preStart + 1];

        // Calculate the number of nodes in the left subtree by searching in postorder
        int numOfNodesInLeft = indexInPostOrder[leftRoot] - postStart + 1;

        TreeNode root = new TreeNode(preorder[preStart]);

        // Recursively construct the left subtree
        root.left = constructTree(
            preStart + 1,
            preStart + numOfNodesInLeft,
            postStart,
            preorder,
            indexInPostOrder
        );

        // Recursively construct the right subtree
        root.right = constructTree(
            preStart + numOfNodesInLeft + 1,
            preEnd,
            postStart + numOfNodesInLeft,
            preorder,
            indexInPostOrder
        );

        return root;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach3.java`](./Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach3.java)

```java
import java.util.*;

public class Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach3 {

    private int preIndex = 0;
    private int postIndex = 0;

    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        return constructTree(preorder, postorder);
    }

    // Helper function to recursively build the tree
    private TreeNode constructTree(int[] preorder, int[] postorder) {
        // Create a new node with the value at the current preorder index
        TreeNode root = new TreeNode(preorder[preIndex++]);

        // Recursively construct the left subtree if the root is not the last of
        // its subtree
        if (root.val != postorder[postIndex]) {
            root.left = constructTree(preorder, postorder);
        }

        // Recursively construct the right subtree if the root is still not the
        // last of its subtree
        if (root.val != postorder[postIndex]) {
            root.right = constructTree(preorder, postorder);
        }

        // Mark this node and its subtree as fully processed
        postIndex++;
        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0889_construct_binary_tree_from_preorder_and_postorder_traversal/java/Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach1Test.java)
- [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0889_construct_binary_tree_from_preorder_and_postorder_traversal/java/Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach2Test.java)
- [`Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0889_construct_binary_tree_from_preorder_and_postorder_traversal/java/Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
