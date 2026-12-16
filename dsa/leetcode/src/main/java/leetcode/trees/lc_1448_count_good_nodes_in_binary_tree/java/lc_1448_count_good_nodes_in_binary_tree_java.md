<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1448 — Count Good Nodes in Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1448** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution1448_CountGoodNodesInBinaryTree_Approach1.java`](./Solution1448_CountGoodNodesInBinaryTree_Approach1.java) · [`Solution1448_CountGoodNodesInBinaryTree_Approach2.java`](./Solution1448_CountGoodNodesInBinaryTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-good-nodes-in-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary tree `root`, a node _X_ in the tree is named **good** if in the path from root to _X_ there are no nodes with a value _greater than_ X.

Return the number of **good** nodes in the binary tree.

**Example 1:**

**![](./images/lc_1448_count_good_nodes_in_binary_tree_img1.png)**
    
    
    **Input:** root = [3,1,4,3,null,1,5]
    **Output:** 4
    **Explanation:** Nodes in blue are **good**.
    Root Node (3) is always a good node.
    Node 4 -> (3,4) is the maximum value in the path starting from the root.
    Node 5 -> (3,4,5) is the maximum value in the path
    Node 3 -> (3,1,3) is the maximum value in the path.

**Example 2:**

**![](./images/lc_1448_count_good_nodes_in_binary_tree_img2.png)**
    
    
    **Input:** root = [3,3,null,4,2]
    **Output:** 3
    **Explanation:** Node 2 -> (3, 3, 2) is not good, because "3" is higher than it.

**Example 3:**
    
    
    **Input:** root = [1]
    **Output:** 1
    **Explanation:** Root is considered as **good**.

**Constraints:**

  * The number of nodes in the binary tree is in the range `[1, 10^5]`.
  * Each node's value is between `[-10^4, 10^4]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple DFS + Recursion Full Guide | O(n) + O(h) | C++ ✔️ — [`Solution1448_CountGoodNodesInBinaryTree_Approach1.java`](./Solution1448_CountGoodNodesInBinaryTree_Approach1.java)

#### 📝 Explanation

<!-- # Good Nodes in Binary Tree 🌳 -->

**Intuition**

Picture yourself walking down a mountain trail from the peak to various points. A "good" spot is one where you haven't encountered any higher elevation than your current position during your journey from the peak.

In our binary tree problem, we're doing something similar - for each node, we check if it's "good" by ensuring no node in the path from root to this node has a value greater than the current node's value.

The key insight? As we traverse down the tree, we need to keep track of the maximum value we've seen so far on the current path. If the current node's value is more than or equal to (`>=`) this maximum, then it's a "good" node!

**Approach**

We're essentially doing a tree traversal while keeping track of one piece of information (the max value seen so far). Each node gets to be judged only against its ancestors, not its cousins or nodes from other branches!

Let's break this down step by step with some visual magic:

**The Big Picture**

**Algorithm Flow**

**Step-by-Step Walkthrough**

Let's trace through our example tree:

**Test Cases**

**Test Case 1: Basic Example**

**Test Case 2: All Nodes Good (Increasing Path)**

**Test Case 3: Only Root Good**

**Test Case 4: Single Node**

**Complexity Analysis**

**Time Complexity: $$O(n)$$**

- We visit each node in the tree exactly once
- At each node, we do constant time operations (comparison, max calculation)
- Since there are $$n$$ nodes, total time is $$O(n)$$

**Space Complexity: $$O(h)$$ where h is the height of the tree**

- The space is used by the recursion stack
- In the worst case (skewed tree), $$h = n$$, so $$O(n)$$
- In the best case (balanced tree), $$h = log(n)$$, so $$O(log n)$$
- Average case for a random binary tree is $$O(log n)$$

<!-- ## The Code

 -->

**Key Insights**

1. **Root is always good**: Since there's no path before the root, it's automatically a good node
2. **Path-dependent**: We need to track the maximum value seen on the current path, not globally
3. **DFS traversal**: We use depth-first search to explore each path from root to leaves
4. **Greedy approach**: At each node, we only need to know the maximum value seen so far on this specific path

_Explanation source: [original post](https://leetcode.com/problems/count-good-nodes-in-binary-tree/solutions/7181534/)_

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
public class Solution1448_CountGoodNodesInBinaryTree_Approach1 {
    public int goodNodes(TreeNode root) {
        return dfs(root, root.val); // start DFS with root value
    }

    private int dfs(TreeNode node, int maxSoFar) {
        if (node == null) return 0; // base case

        int count = 0;
        if (node.val >= maxSoFar) count = 1; // good node?

        // update max value seen so far
        maxSoFar = Math.max(maxSoFar, node.val);

        // recurse left and right
        count += dfs(node.left, maxSoFar);
        count += dfs(node.right, maxSoFar);

        return count;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1448_CountGoodNodesInBinaryTree_Approach2.java`](./Solution1448_CountGoodNodesInBinaryTree_Approach2.java)

```java
import java.util.*;

public class Solution1448_CountGoodNodesInBinaryTree_Approach2 {

    public int goodNodes(TreeNode root) {
        return helper(root, -99999);
    }

    public int helper(TreeNode root, int max) {
        if (root == null) return 0;

        int res = root.val >= max ? 1 : 0;

        res += helper(root.left, Math.max(root.val, max));
        res += helper(root.right, Math.max(root.val, max));

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1448_CountGoodNodesInBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1448_count_good_nodes_in_binary_tree/java/Solution1448_CountGoodNodesInBinaryTree_Approach1Test.java)
- [`Solution1448_CountGoodNodesInBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1448_count_good_nodes_in_binary_tree/java/Solution1448_CountGoodNodesInBinaryTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
