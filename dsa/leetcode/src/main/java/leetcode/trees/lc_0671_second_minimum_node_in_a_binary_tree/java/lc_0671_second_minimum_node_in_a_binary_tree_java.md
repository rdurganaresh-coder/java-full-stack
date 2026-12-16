<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #671 — Second Minimum Node In a Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#671** | 🟢 Easy | Tree, Depth-First Search, Binary Tree | [`Solution0671_SecondMinimumNodeInABinaryTree.java`](./Solution0671_SecondMinimumNodeInABinaryTree.java) | [Open Problem](https://leetcode.com/problems/second-minimum-node-in-a-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a non-empty special binary tree consisting of nodes with the non-negative value, where each node in this tree has exactly `two` or `zero` sub-node. If the node has two sub-nodes, then this node's value is the smaller value among its two sub-nodes. More formally, the property `root.val = min(root.left.val, root.right.val)` always holds.

Given such a binary tree, you need to output the **second minimum** value in the set made of all the nodes' value in the whole tree.

If no such second minimum value exists, output -1 instead.

**Example 1:**

![](./images/lc_0671_second_minimum_node_in_a_binary_tree_img1.jpg)
    
    
    **Input:** root = [2,2,5,null,null,5,7]
    **Output:** 5
    **Explanation:** The smallest value is 2, the second smallest value is 5.
    

**Example 2:**

![](./images/lc_0671_second_minimum_node_in_a_binary_tree_img2.jpg)
    
    
    **Input:** root = [2,2,2]
    **Output:** -1
    **Explanation:** The smallest value is 2, but there isn't any second smallest value.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 25]`.
  * `1 <= Node.val <= 2^31 - 1`
  * `root.val == min(root.left.val, root.right.val)` for each internal node of the tree.

---

## ☕ Java Solutions

### 💡 Approach 1: 🌟🪄 The Easiest Beginner-Friendly Guide to Finding the Second Minimum in a Binary Tree 🌳💡 — [`Solution0671_SecondMinimumNodeInABinaryTree.java`](./Solution0671_SecondMinimumNodeInABinaryTree.java)

#### 📝 Explanation

**Problem Explanation✨**

**Input:** 📥 A Binary Tree. (Check the constraints given below!!)
**Output:** 📤 Integer (2nd Min value in the binary tree (or) -1 if there is no such node).

**Constraints:**
- The number of nodes in the tree is in the range [1, 25].
- 1 <= Node.val <= 2^31 - 1
- Each node in this tree has exactly $$2$$ or $$0$$ children.
- $$root.val == min(root.left.val, root.right.val)$$ for each internal node of the tree.

---

**Intuition💡**

<!-- Describe your first thoughts on how to solve this problem. -->
- Did you see the 3rd constraint? What does it mean? It means that every node contains the minimum of its children(Except the leaf nodes).
- This means that as level goes higher from bottom, the values of the nodes keep decreasing.
- Therefore, root node has the minimum value.
- We have to find 2nd minimum value right! As we know that root node has the min value, we are sure that 2nd min node is definitely greater that root node.
- So, we can traverse through the tree and find the 2nd min node.(**BFS** or **DFS**)

---

**Approach🤔**

<!-- Describe your approach to solving the problem. -->
1. **Initialization**:
    - Use a queue (for BFS) or a stack (for DFS) to traverse the tree.
    - Start with the root node and note its value as the smallest value (minVal).
    - Maintain a variable secondMin initialized to Infinity.

2. **Tree** **Traversal**:
    - Visit each node and compare its value:
    - If the node's value is greater than minVal and smaller than secondMin, update secondMin.
    - Add the node’s children to the queue/stack if they exist.
3. **Return** **the** **Result**:
    - If secondMin remains Infinity (indicating no valid second minimum exists), return -1.
    - Otherwise, return secondMin.
---

---
**Complexity📈**

- Time complexity: $$O(N)$$, where 𝑁 is the number of nodes in the tree. We traverse each node once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(H)$$, where 𝐻 is the height of the tree (space required for the queue or stack).
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
---
**Code💻**

_Explanation source: [original post](https://leetcode.com/problems/second-minimum-node-in-a-binary-tree/solutions/6181734/)_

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

public class Solution0671_SecondMinimumNodeInABinaryTree {
    public int findSecondMinimumValue(TreeNode root) {
        if (root.left == null) return -1;

        Queue<TreeNode> nodesQueue = new LinkedList<>();
        nodesQueue.add(root);
        int secondMin = Integer.MAX_VALUE;
        int minVal = root.val;
        boolean found = false;

        while (!nodesQueue.isEmpty()) {
            TreeNode currentNode = nodesQueue.poll();

            if (currentNode.left != null) {
                nodesQueue.add(currentNode.left);
                nodesQueue.add(currentNode.right);

                if (currentNode.left.val > minVal) {
                    secondMin = Math.min(secondMin, currentNode.left.val);
                    found = true;
                }

                if (currentNode.right.val > minVal) {
                    secondMin = Math.min(secondMin, currentNode.right.val);
                    found = true;
                }
            }
        }

        return found ? secondMin : -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0671_SecondMinimumNodeInABinaryTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0671_second_minimum_node_in_a_binary_tree/java/Solution0671_SecondMinimumNodeInABinaryTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
