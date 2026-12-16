<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1028 — Recover a Tree From Preorder Traversal

### *Trees & Tries · String, Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1028** | 🔴 Hard | String, Tree, Depth-First Search, Binary Tree | [`Solution1028_RecoverATreeFromPreorderTraversal_Approach1.java`](./Solution1028_RecoverATreeFromPreorderTraversal_Approach1.java) · [`Solution1028_RecoverATreeFromPreorderTraversal_Approach2.java`](./Solution1028_RecoverATreeFromPreorderTraversal_Approach2.java) · [`Solution1028_RecoverATreeFromPreorderTraversal_Approach3.java`](./Solution1028_RecoverATreeFromPreorderTraversal_Approach3.java) | [Open Problem](https://leetcode.com/problems/recover-a-tree-from-preorder-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We run a preorder depth-first search (DFS) on the `root` of a binary tree.

At each node in this traversal, we output `D` dashes (where `D` is the depth of this node), then we output the value of this node. If the depth of a node is `D`, the depth of its immediate child is `D + 1`. The depth of the `root` node is `0`.

If a node has only one child, that child is guaranteed to be **the left child**.

Given the output `traversal` of this traversal, recover the tree and return _its_ `root`.

**Example 1:**

![](./images/lc_1028_recover_a_tree_from_preorder_traversal_img1.png)
    
    
    **Input:** traversal = "1-2--3--4-5--6--7"
    **Output:** [1,2,5,3,4,6,7]
    

**Example 2:**

![](./images/lc_1028_recover_a_tree_from_preorder_traversal_img2.png)
    
    
    **Input:** traversal = "1-2--3---4-5--6---7"
    **Output:** [1,2,5,3,null,6,null,4,null,7]
    

**Example 3:**

![](./images/lc_1028_recover_a_tree_from_preorder_traversal_img3.png)
    
    
    **Input:** traversal = "1-401--349---90--88"
    **Output:** [1,401,null,349,88,90]
    

**Constraints:**

  * The number of nodes in the original tree is in the range `[1, 1000]`.
  * `1 <= Node.val <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1028_RecoverATreeFromPreorderTraversal_Approach1.java`](./Solution1028_RecoverATreeFromPreorderTraversal_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Youtube**

---

**🚀 **Beats 100% | Recover Binary Tree From Preorder Traversal | DFS Solution 🌳**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

We are given a **preorder traversal string** of a binary tree where:
- The number of dashes (`-`) before a node represents its **depth**.
- A node at depth `D` will have its children at depth `D+1`.
- A node with **only one child** will always have a **left child** first.

Our goal is to reconstruct the binary tree and return its **root**.

**Example**

**Input**

**Output**

---
**🚀 Approach Overview**

- **Preorder DFS Parsing:**
  - Read numbers from the traversal string.
  - Count dashes to determine depth.
  - Recursively attach children to parent nodes.

- **Recursive Helper Function:**
  - Extract number values.
  - Determine child placement (left or right).
  - Move to the next node using **depth tracking**.

---
**💡 Why This Approach?**

1. **Recursive Parsing Ensures Correct Structure:**
   - Each node is placed at the correct depth and order.

2. **Efficient String Parsing:**
   - We traverse the string **once** (`O(n)`).

3. **Minimal Space Usage:**
   - Only `O(n)` additional space for recursion.

---
**⏳ Complexity Analysis**

- **Time Complexity:** `O(n)` → We traverse the string once.
- **Space Complexity:** `O(n)` → For recursion stack.

---

**📝 Code Implementations**

---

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

_Explanation source: [original post](https://leetcode.com/problems/recover-a-tree-from-preorder-traversal/solutions/6453706/)_

```java
import java.util.*;

public class Solution1028_RecoverATreeFromPreorderTraversal_Approach1 {

    static int index = 0;

    public TreeNode recoverFromPreorder(String traversal) {
        index = 0;
        return helper(traversal, 0);
    }

    private TreeNode helper(String traversal, int depth) {
        if (index >= traversal.length()) return null;
        // Count the number of dashes
        int dashCount = 0;
        while (
            (index + dashCount) < traversal.length() &&
            traversal.charAt(index + dashCount) == '-'
        ) {
            dashCount++;
        }

        // If the number of dashes doesn't match the current depth, return null
        if (dashCount != depth) return null;

        // Move index past the dashes
        index += dashCount;

        // Extract the node value
        int value = 0;
        while (
            index < traversal.length() &&
            Character.isDigit(traversal.charAt(index))
        ) {
            value = value * 10 + (traversal.charAt(index++) - '0');
        }

        // Create the current node
        TreeNode node = new TreeNode(value);

        // Recursively build the left and right subtrees
        node.left = helper(traversal, depth + 1);
        node.right = helper(traversal, depth + 1);

        return node;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1028_RecoverATreeFromPreorderTraversal_Approach2.java`](./Solution1028_RecoverATreeFromPreorderTraversal_Approach2.java)

```java
import java.util.*;

public class Solution1028_RecoverATreeFromPreorderTraversal_Approach2 {

    public TreeNode recoverFromPreorder(String traversal) {
        Stack<TreeNode> stack = new Stack<>();
        int index = 0;

        while (index < traversal.length()) {
            // Count the number of dashes
            int depth = 0;
            while (
                index < traversal.length() && traversal.charAt(index) == '-'
            ) {
                depth++;
                index++;
            }

            // Extract the node value
            int value = 0;
            while (
                index < traversal.length() &&
                Character.isDigit(traversal.charAt(index))
            ) {
                value = value * 10 + (traversal.charAt(index) - '0');
                index++;
            }

            // Create the current node
            TreeNode node = new TreeNode(value);

            // Adjust the stack to the correct depth
            while (stack.size() > depth) {
                stack.pop();
            }

            // Attach the node to the parent
            if (!stack.empty()) {
                if (stack.peek().left == null) {
                    stack.peek().left = node;
                } else {
                    stack.peek().right = node;
                }
            }

            // Push the current node onto the stack
            stack.push(node);
        }

        // The root is the first node in the stack
        while (stack.size() > 1) {
            stack.pop();
        }

        return stack.peek();
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1028_RecoverATreeFromPreorderTraversal_Approach3.java`](./Solution1028_RecoverATreeFromPreorderTraversal_Approach3.java)

```java
import java.util.*;

public class Solution1028_RecoverATreeFromPreorderTraversal_Approach3 {

    public TreeNode recoverFromPreorder(String traversal) {
        // List to track the last node at each depth
        List<TreeNode> levels = new ArrayList<>();
        int index = 0, n = traversal.length();

        while (index < n) {
            // Count depth (number of dashes)
            int depth = 0;
            while (index < n && traversal.charAt(index) == '-') {
                depth++;
                index++;
            }

            // Extract node value
            int value = 0;
            while (index < n && Character.isDigit(traversal.charAt(index))) {
                value = value * 10 + (traversal.charAt(index) - '0');
                index++;
            }

            // Create the new node
            TreeNode node = new TreeNode(value);

            // Adjust levels list to match the current depth
            if (depth < levels.size()) {
                levels.set(depth, node);
            } else {
                levels.add(node);
            }

            // Attach the node to its parent
            if (depth > 0) {
                TreeNode parent = levels.get(depth - 1);
                if (parent.left == null) {
                    parent.left = node;
                } else {
                    parent.right = node;
                }
            }
        }

        // The root node is always at index 0
        return levels.get(0);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1028_RecoverATreeFromPreorderTraversal_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1028_recover_a_tree_from_preorder_traversal/java/Solution1028_RecoverATreeFromPreorderTraversal_Approach1Test.java)
- [`Solution1028_RecoverATreeFromPreorderTraversal_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1028_recover_a_tree_from_preorder_traversal/java/Solution1028_RecoverATreeFromPreorderTraversal_Approach2Test.java)
- [`Solution1028_RecoverATreeFromPreorderTraversal_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1028_recover_a_tree_from_preorder_traversal/java/Solution1028_RecoverATreeFromPreorderTraversal_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
