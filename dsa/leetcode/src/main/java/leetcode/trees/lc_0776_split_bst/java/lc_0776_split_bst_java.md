<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #776 — Split BST

### *Trees & Tries · Tree, Binary Search Tree, Recursion, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#776** | 🟡 Medium | Tree, Binary Search Tree, Recursion, Binary Tree | [`Solution0776_SplitBst_Approach1.java`](./Solution0776_SplitBst_Approach1.java) · [`Solution0776_SplitBst_Approach2.java`](./Solution0776_SplitBst_Approach2.java) · [`Solution0776_SplitBst_Approach3.java`](./Solution0776_SplitBst_Approach3.java) | [Open Problem](https://leetcode.com/problems/split-bst/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/split-bst/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0776_SplitBst_Approach1.java`](./Solution0776_SplitBst_Approach1.java)

```java
import java.util.*;

public class Solution0776_SplitBst_Approach1 {

    public TreeNode[] splitBST(TreeNode root, int target) {
        // Base case: if root is null, return an array with two null elements
        if (root == null) {
            return new TreeNode[2];
        }

        // If root's value is greater than target, recursively split left subtree
        if (root.val > target) {
            TreeNode[] left = splitBST(root.left, target);
            // Attach the right part of the split to root's left subtree
            root.left = left[1];
            return new TreeNode[] { left[0], root };
        } else {
            // Otherwise, recursively split right subtree
            TreeNode[] right = splitBST(root.right, target);
            // Attach the left part of the split to root's right subtree
            root.right = right[0];
            return new TreeNode[] { root, right[1] };
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0776_SplitBst_Approach2.java`](./Solution0776_SplitBst_Approach2.java)

```java
import java.util.*;

public class Solution0776_SplitBst_Approach2 {

    public TreeNode[] splitBST(TreeNode root, int target) {
        // Array to store the two split trees
        TreeNode[] ans = new TreeNode[2];

        // If the root is null, return the empty array
        if (root == null) {
            return ans;
        }

        // Stack to traverse the tree and find the split point
        Stack<TreeNode> stack = new Stack<>();

        // Find the node with the value closest to the target
        while (root != null) {
            stack.push(root);
            if (root.val > target) {
                root = root.left;
            } else {
                root = root.right;
            }
        }

        // Process nodes in reverse order from the stack to perform the split
        while (!stack.isEmpty()) {
            TreeNode curr = stack.pop();
            if (curr.val > target) {
                // Assign current node's left child to the subtree
                // containing nodes greater than the target
                curr.left = ans[1];
                // current node becomes the new root of this subtree
                ans[1] = curr;
            } else {
                // Assign current node's right child to the subtree
                // containing nodes smaller than the target
                curr.right = ans[0];
                // current node becomes the new root of this subtree
                ans[0] = curr;
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0776_SplitBst_Approach3.java`](./Solution0776_SplitBst_Approach3.java)

```java
import java.util.*;

public class Solution0776_SplitBst_Approach3 {

    public static TreeNode[] splitBST(TreeNode root, int target) {
        // Create dummy nodes to hold the split tree parts
        TreeNode dummySm = new TreeNode(0);
        TreeNode curSm = dummySm;
        TreeNode dummyLg = new TreeNode(0);
        TreeNode curLg = dummyLg;

        // Start traversal from the root
        TreeNode current = root;
        TreeNode nextNode;

        while (current != null) {
            if (current.val <= target) {
                // Attach the current node to the tree
                // with values less than or equal to the target
                curSm.right = current;
                curSm = current;

                // Move to the right subtree
                nextNode = current.right;

                // Clear the right pointer of current node
                curSm.right = null;

                current = nextNode;
            } else {
                // Attach the current node to the tree
                // with values greather to the target
                curLg.left = current;
                curLg = current;

                // Move to the left subtree
                nextNode = current.left;

                // Clear the left pointer of current node
                curLg.left = null;

                current = nextNode;
            }
        }

        // Return the split parts as an array
        return new TreeNode[] { dummySm.right, dummyLg.left };
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0776_SplitBst_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0776_split_bst/java/Solution0776_SplitBst_Approach1Test.java)
- [`Solution0776_SplitBst_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0776_split_bst/java/Solution0776_SplitBst_Approach2Test.java)
- [`Solution0776_SplitBst_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0776_split_bst/java/Solution0776_SplitBst_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
