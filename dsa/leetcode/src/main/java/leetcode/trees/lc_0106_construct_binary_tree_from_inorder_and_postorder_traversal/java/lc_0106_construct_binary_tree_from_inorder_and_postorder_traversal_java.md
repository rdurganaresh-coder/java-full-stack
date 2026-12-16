<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #106 — Construct Binary Tree from Inorder and Postorder Traversal

### *Trees & Tries · Array, Hash Table, Divide and Conquer, Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#106** | 🟡 Medium | Array, Hash Table, Divide and Conquer, Tree, Binary Tree | [`Solution0106_ConstructBinaryTreeFromInorderAndPostorderTraversal.java`](./Solution0106_ConstructBinaryTreeFromInorderAndPostorderTraversal.java) | [Open Problem](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integer arrays `inorder` and `postorder` where `inorder` is the inorder traversal of a binary tree and `postorder` is the postorder traversal of the same tree, construct and return _the binary tree_.

**Example 1:**

![](./images/lc_0106_construct_binary_tree_from_inorder_and_postorder_traversal_img1.jpg)
    
    
    **Input:** inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]
    **Output:** [3,9,20,null,null,15,7]
    

**Example 2:**
    
    
    **Input:** inorder = [-1], postorder = [-1]
    **Output:** [-1]
    

**Constraints:**

  * `1 <= inorder.length <= 3000`
  * `postorder.length == inorder.length`
  * `-3000 <= inorder[i], postorder[i] <= 3000`
  * `inorder` and `postorder` consist of **unique** values.
  * Each value of `postorder` also appears in `inorder`.
  * `inorder` is **guaranteed** to be the inorder traversal of the tree.
  * `postorder` is **guaranteed** to be the postorder traversal of the tree.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0106_ConstructBinaryTreeFromInorderAndPostorderTraversal.java`](./Solution0106_ConstructBinaryTreeFromInorderAndPostorderTraversal.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To construct a binary tree from inorder and postorder traversal arrays, we first need to understand what each of these traversals represents.
Inorder traversal visits the nodes in ascending order of their values, i.e., left child, parent, and right child. On the other hand, postorder traversal visits the nodes in the order left child, right child, and parent.
Knowing this, we can say that the last element in the postorder array is the root node, and its index in the inorder array divides the tree into left and right subtrees. We can recursively apply this logic to construct the entire binary tree.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Start with the last element of the postorder array as the root node.
2. Find the index of the root node in the inorder array.
3. Divide the inorder array into left and right subtrees based on the index of the root node.
4. Divide the postorder array into left and right subtrees based on the number of elements
in the left and right subtrees of the inorder array.
5. Recursively construct the left and right subtrees.

**Complexity**

- Time complexity:
The time complexity of this algorithm is O(n), where n is the number of nodes in the tree. We visit each node only once.

- Space complexity:
The space complexity of this algorithm is O(n). We create a hashmap to store the indices of the inorder traversal, which takes O(n) space. Additionally, the recursive call stack can go up to O(n) in the worst case if the binary tree is skewed.

**Please Upvote\uD83D\uDC4D\uD83D\uDC4D**

**Please Comment\uD83D\uDC4D\uD83D\uDC4D**

_Explanation source: [original post](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/solutions/3302159/)_

```java
import java.util.*;

public class Solution0106_ConstructBinaryTreeFromInorderAndPostorderTraversal {

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        HashMap<Integer, Integer> inMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inMap.put(inorder[i], i);
        }
        return helper(
            inorder,
            0,
            inorder.length - 1,
            postorder,
            0,
            postorder.length - 1,
            inMap
        );
    }

    public TreeNode helper(
        int[] inorder,
        int iStart,
        int iEnd,
        int[] postorder,
        int pStart,
        int pEnd,
        HashMap<Integer, Integer> inMap
    ) {
        if (pStart > pEnd || iStart > iEnd) {
            return null;
        }
        TreeNode root = new TreeNode(postorder[pEnd]);
        int index = inMap.get(postorder[pEnd]);
        int numsLeft = index - iStart;
        root.left =
            helper(
                inorder,
                iStart,
                index - 1,
                postorder,
                pStart,
                pStart + numsLeft - 1,
                inMap
            );
        root.right =
            helper(
                inorder,
                index + 1,
                iEnd,
                postorder,
                pStart + numsLeft,
                pEnd - 1,
                inMap
            );
        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0106_ConstructBinaryTreeFromInorderAndPostorderTraversalTest.java`](../../../../../../test/java/leetcode/trees/lc_0106_construct_binary_tree_from_inorder_and_postorder_traversal/java/Solution0106_ConstructBinaryTreeFromInorderAndPostorderTraversalTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
