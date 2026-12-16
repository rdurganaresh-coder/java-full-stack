<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #94 — Binary Tree Inorder Traversal

### *Trees & Tries · Stack, Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#94** | 🟢 Easy | Stack, Tree, Depth-First Search, Binary Tree | [`Solution0094_BinaryTreeInorderTraversal_Approach1.java`](./Solution0094_BinaryTreeInorderTraversal_Approach1.java) · [`Solution0094_BinaryTreeInorderTraversal_Approach2.java`](./Solution0094_BinaryTreeInorderTraversal_Approach2.java) · [`Solution0094_BinaryTreeInorderTraversal_Approach3.java`](./Solution0094_BinaryTreeInorderTraversal_Approach3.java) | [Open Problem](https://leetcode.com/problems/binary-tree-inorder-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the inorder traversal of its nodes' values_.

**Example 1:**

**Input:** root = [1,null,2,3]

**Output:** [1,3,2]

**Explanation:**

![](./images/lc_0094_binary_tree_inorder_traversal_img1.png)

**Example 2:**

**Input:** root = [1,2,3,4,5,null,8,null,null,6,7,9]

**Output:** [4,2,6,5,7,1,3,9,8]

**Explanation:**

![](./images/lc_0094_binary_tree_inorder_traversal_img2.png)

**Example 3:**

**Input:** root = []

**Output:** []

**Example 4:**

**Input:** root = [1]

**Output:** [1]

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 100]`.
  * `-100 <= Node.val <= 100`



**Follow up:** Recursive solution is trivial, could you do it iteratively?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0094_BinaryTreeInorderTraversal_Approach1.java`](./Solution0094_BinaryTreeInorderTraversal_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<Integer>();

        Stack<TreeNode> stack = new Stack<TreeNode>();
        TreeNode cur = root;

        while(cur!=null || !stack.empty()){
            while(cur!=null){
                stack.add(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            list.add(cur.val);
            cur = cur.right;
        }

        return list;
    }

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-inorder-traversal/solutions/31213/)_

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
public class Solution0094_BinaryTreeInorderTraversal_Approach1 {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        helper(root, res);
        return res;
    }

    public void helper(TreeNode root, List<Integer> res) {
        if (root != null) {
            helper(root.left, res);
            res.add(root.val);
            helper(root.right, res);
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0094_BinaryTreeInorderTraversal_Approach2.java`](./Solution0094_BinaryTreeInorderTraversal_Approach2.java)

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
public class Solution0094_BinaryTreeInorderTraversal_Approach2 {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode curr = root;
        while (curr != null || !stack.isEmpty()) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            res.add(curr.val);
            curr = curr.right;
        }
        return res;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0094_BinaryTreeInorderTraversal_Approach3.java`](./Solution0094_BinaryTreeInorderTraversal_Approach3.java)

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
public class Solution0094_BinaryTreeInorderTraversal_Approach3 {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        TreeNode curr = root;
        TreeNode pre;

        while (curr != null) {
            if (curr.left == null) {
                res.add(curr.val);
                curr = curr.right; // move to next right node
            } else { // has a left subtree
                pre = curr.left;
                // Find the rightmost node in the left subtree, or the node that already points to curr
                while (pre.right != null && pre.right != curr) {
                    pre = pre.right;
                }
                
                if (pre.right == null) { 
                    // Establish a temporary thread back to the current node
                    pre.right = curr;
                    curr = curr.left;
                } else { 
                    // The thread already exists, which means we've returned to curr after visiting left subtree
                    pre.right = null; // Restore the tree
                    res.add(curr.val); // Add the current node to result
                    curr = curr.right; // Move to the right subtree
                }
            }
        }
        
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0094_BinaryTreeInorderTraversal_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0094_binary_tree_inorder_traversal/java/Solution0094_BinaryTreeInorderTraversal_Approach1Test.java)
- [`Solution0094_BinaryTreeInorderTraversal_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0094_binary_tree_inorder_traversal/java/Solution0094_BinaryTreeInorderTraversal_Approach2Test.java)
- [`Solution0094_BinaryTreeInorderTraversal_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0094_binary_tree_inorder_traversal/java/Solution0094_BinaryTreeInorderTraversal_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
