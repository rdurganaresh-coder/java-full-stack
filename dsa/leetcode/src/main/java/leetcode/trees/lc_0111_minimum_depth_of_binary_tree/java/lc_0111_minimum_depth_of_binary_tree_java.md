<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #111 — Minimum Depth of Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#111** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0111_MinimumDepthOfBinaryTree.java`](./Solution0111_MinimumDepthOfBinaryTree.java) | [Open Problem](https://leetcode.com/problems/minimum-depth-of-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary tree, find its minimum depth.

The minimum depth is the number of nodes along the shortest path from the root node down to the nearest leaf node.

**Note:** A leaf is a node with no children.

**Example 1:**

![](./images/lc_0111_minimum_depth_of_binary_tree_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** root = [2,null,3,null,4,null,5,null,6]
    **Output:** 5
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^5]`.
  * `-1000 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0111_MinimumDepthOfBinaryTree.java`](./Solution0111_MinimumDepthOfBinaryTree.java)

#### 📝 Explanation

**Intuition**

The **minimum depth** of a binary tree is defined as the number of nodes along the shortest path from the root node down to the nearest leaf node. A leaf node is a node that does not have any children. We can solve this problem using a **Breadth-First Search (BFS)** or a **Depth-First Search (DFS)** approach.

**Key Observations**

- A **leaf node** is a node that has no left or right children.
- The **minimum depth** is the smallest number of edges from the root to a leaf node.

We can use **BFS** (Level-Order Traversal) to find the shortest path to the nearest leaf. This is because BFS explores nodes level by level, and as soon as we find a leaf, we can be sure it's the closest one. The first leaf we encounter in BFS will correspond to the minimum depth.

Alternatively, we can also use **DFS** where we explore the tree from the root to the leaves, keeping track of the current depth. When we encounter a leaf, we check if it's the smallest depth we've encountered so far.

**Approach**

1. **Using BFS** (Optimal for this problem):
    - Start at the root and perform a level-order traversal.
    - For each level, check if the node is a leaf. The first leaf node encountered will be the minimum depth node.
    - This approach ensures that the first leaf node we encounter is at the minimum depth.

2. **Using DFS**:
    - Start from the root and recursively calculate the depth of the left and right subtrees.
    - The depth of a node is `1 + min(depth_of_left_subtree, depth_of_right_subtree)`. If a node has no left or right child, treat the depth of that child as infinite.

**Algorithm Steps**

1. **For BFS**:
    - Initialize a queue with the root node and its depth.
    - Traverse the tree level by level, adding children to the queue.
    - When a leaf node is encountered, return the current depth.

2. **For DFS**:
    - If the node is `null`, return an infinite depth (`infinity`).
    - If the node is a leaf, return depth `1`.
    - Recursively calculate the depth for the left and right subtrees, and return `1 + min(left_depth, right_depth)`.

**Code Implementation:** ( Comments are added for easy to understand )**

**C++ Solution** (using BFS)**

**Java Solution** (using BFS)**

**Python Solution** (using BFS)**

**Example Walkthrough**

**Example 1**

- **Input**: `root = [3,9,20,null,null,15,7]`
- **Output**: `2`
    - The tree looks like:

    - The shortest path to a leaf is from `3 -> 9`, so the minimum depth is `2`.

**Example 2**

- **Input**: `root = [2,null,3,null,4,null,5,null,6]`
- **Output**: `5`
    - The tree is a skewed tree where each node has only a right child.
    - The shortest path to a leaf is `2 -> 3 -> 4 -> 5 -> 6`, so the minimum depth is `5`.

**Time Complexity**

- **Time Complexity**: O(n), where n is the number of nodes in the tree. We visit each node once during the BFS traversal.
- **Space Complexity**: O(n), due to the space required for the queue. In the worst case, the queue can hold all nodes of the tree (e.g., in the case of a skewed tree).

_Explanation source: [original post](https://leetcode.com/problems/minimum-depth-of-binary-tree/solutions/6108825/)_

```java
import java.util.*;
public class Solution0111_MinimumDepthOfBinaryTree {
    public int minDepth(TreeNode root) {
        if (root == null) return 0;  // If the tree is empty, return depth 0

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int depth = 1;  // Start with depth 1 as we are at the root
        
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                
                // If it's a leaf node, return the current depth
                if (node.left == null && node.right == null) {
                    return depth;
                }
                
                // Add left and right children to the queue, if they exist
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            depth++;
        }
        
        return 0;  // This line will never be reached if the tree is valid
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0111_MinimumDepthOfBinaryTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0111_minimum_depth_of_binary_tree/java/Solution0111_MinimumDepthOfBinaryTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
