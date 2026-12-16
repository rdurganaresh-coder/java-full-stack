<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #98 — Validate Binary Search Tree

### *Trees & Tries · Tree, Depth-First Search, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#98** | 🟡 Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | [`Solution0098_ValidateBinarySearchTree.java`](./Solution0098_ValidateBinarySearchTree.java) | [Open Problem](https://leetcode.com/problems/validate-binary-search-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, _determine if it is a valid binary search tree (BST)_.

A **valid BST** is defined as follows:

  * The left subtree of a node contains only nodes with keys **strictly less than** the node's key.
  * The right subtree of a node contains only nodes with keys **strictly greater than** the node's key.
  * Both the left and right subtrees must also be binary search trees.



**Example 1:**

![](./images/lc_0098_validate_binary_search_tree_img1.jpg)
    
    
    **Input:** root = [2,1,3]
    **Output:** true
    

**Example 2:**

![](./images/lc_0098_validate_binary_search_tree_img2.jpg)
    
    
    **Input:** root = [5,1,4,null,null,3,6]
    **Output:** false
    **Explanation:** The root node's value is 5 but its right child's value is 4.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-2^31 <= Node.val <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0098_ValidateBinarySearchTree.java`](./Solution0098_ValidateBinarySearchTree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

I will show you all how to tackle various tree questions using iterative inorder traversal. First one is the standard iterative inorder traversal using stack. Hope everyone agrees with this solution.

Question : [Binary Tree Inorder Traversal][1]

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        if(root == null) return list;
        Stack<TreeNode> stack = new Stack<>();
        while(root != null || !stack.empty()){
            while(root != null){
                stack.push(root);
                root = root.left;
            }
            root = stack.pop();
            list.add(root.val);
            root = root.right;

        }
        return list;
    }

Now, we can use this structure to find the Kth smallest element in BST.

Question : [Kth Smallest Element in a BST][2]

     public int kthSmallest(TreeNode root, int k) {
         Stack<TreeNode> stack = new Stack<>();
         while(root != null || !stack.isEmpty()) {
             while(root != null) {
                 stack.push(root);
                 root = root.left;
             }
             root = stack.pop();
             if(--k == 0) break;
             root = root.right;
         }
         return root.val;
     }

We can also use this structure to solve BST validation question.

Question : [Validate Binary Search Tree][3]

    public boolean isValidBST(TreeNode root) {
       if (root == null) return true;
       Stack<TreeNode> stack = new Stack<>();
       TreeNode pre = null;
       while (root != null || !stack.isEmpty()) {
          while (root != null) {
             stack.push(root);
             root = root.left;
          }
          root = stack.pop();
          if(pre != null && root.val <= pre.val) return false;
          pre = root;
          root = root.right;
       }
       return true;
    }

  [1]: https://leetcode.com/problems/binary-tree-inorder-traversal/
  [2]: https://leetcode.com/problems/kth-smallest-element-in-a-bst/
  [3]: https://leetcode.com/problems/validate-binary-search-tree/

_Explanation source: [original post](https://leetcode.com/problems/validate-binary-search-tree/solutions/32112/)_

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode() {}
 * TreeNode(int val) { this.val = val; }
 * TreeNode(int val, TreeNode left, TreeNode right) {
 * this.val = val;
 * this.left = left;
 * this.right = right;
 * }
 * }
 */
public class Solution0098_ValidateBinarySearchTree {

    public boolean isValidBST(TreeNode root) {
        if (root == null) return true;
        return dfs(root, null, null);
    }

    private boolean dfs(TreeNode root, Integer min, Integer max) {
        if (root == null) return true;

        if (
            (min != null && root.val <= min) || max != null && root.val >= max
        ) {
            return false;
        }

        return dfs(root.left, min, root.val) && dfs(root.right, root.val, max);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0098_ValidateBinarySearchTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0098_validate_binary_search_tree/java/Solution0098_ValidateBinarySearchTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
