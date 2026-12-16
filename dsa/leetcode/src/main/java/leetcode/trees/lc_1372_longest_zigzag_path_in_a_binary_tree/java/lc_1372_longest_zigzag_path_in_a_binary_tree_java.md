<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1372 — Longest ZigZag Path in a Binary Tree

### *Trees & Tries · Dynamic Programming, Tree, Depth-First Search, Binary Tree, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1372** | 🟡 Medium | Dynamic Programming, Tree, Depth-First Search, Binary Tree, DP on Trees | [`Solution1372_LongestZigzagPathInABinaryTree_Approach1.java`](./Solution1372_LongestZigzagPathInABinaryTree_Approach1.java) · [`Solution1372_LongestZigzagPathInABinaryTree_Approach2.java`](./Solution1372_LongestZigzagPathInABinaryTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/longest-zigzag-path-in-a-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary tree.

A ZigZag path for a binary tree is defined as follow:

  * Choose **any** node in the binary tree and a direction (right or left).
  * If the current direction is right, move to the right child of the current node; otherwise, move to the left child.
  * Change the direction from right to left or from left to right.
  * Repeat the second and third steps until you can't move in the tree.



Zigzag length is defined as the number of nodes visited - 1. (A single node has a length of 0).

Return _the longest**ZigZag** path contained in that tree_.

**Example 1:**

![](./images/lc_1372_longest_zigzag_path_in_a_binary_tree_img1.png)
    
    
    **Input:** root = [1,null,1,1,1,null,null,1,1,null,1,null,null,null,1]
    **Output:** 3
    **Explanation:** Longest ZigZag path in blue nodes (right -> left -> right).
    

**Example 2:**

![](./images/lc_1372_longest_zigzag_path_in_a_binary_tree_img2.png)
    
    
    **Input:** root = [1,1,1,null,1,null,null,1,1,null,1]
    **Output:** 4
    **Explanation:** Longest ZigZag path in blue nodes (left -> right -> left -> right).
    

**Example 3:**
    
    
    **Input:** root = [1]
    **Output:** 0
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 5 * 10^4]`.
  * `1 <= Node.val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1372_LongestZigzagPathInABinaryTree_Approach1.java`](./Solution1372_LongestZigzagPathInABinaryTree_Approach1.java)

```java
import java.util.*;

public class Solution1372_LongestZigzagPathInABinaryTree_Approach1 {
    int pathLength = 0;
    private void dfs(TreeNode node, boolean goLeft, int steps) {
        if (node == null) {
            return;
        }
        pathLength = Math.max(pathLength, steps);
        if (goLeft) {
            dfs(node.left, false, steps + 1);
            dfs(node.right, true, 1);
        } else {
            dfs(node.left, false, 1);
            dfs(node.right, true, steps + 1);
        }
    }

    public int longestZigZag(TreeNode root) {
        dfs(root, true, 0);
        return pathLength;
    }
}
```

### 💡 Approach 2: Detailed Guide using DFS | O(n) | C++ & others ✔️ — [`Solution1372_LongestZigzagPathInABinaryTree_Approach2.java`](./Solution1372_LongestZigzagPathInABinaryTree_Approach2.java)

#### 📝 Explanation

<!-- # Binary Tree Longest ZigZag Path 🌳 -->

**What's the problem asking?**

Imagine you're a pinball bouncing through a binary tree - but here's the catch: every time you move, you MUST change direction! If you went left last time, you MUST go right next. If you went right, you MUST go left.

The goal: find the longest possible zigzag dance through the tree!

Zigzag length = `number of nodes visited - 1`.

So:
- Just a single node = length `0`.
- One step left = length `1`.
- Left → Right → Left = length `3` nodes visited → length = `2`. ✔️

**Approach**

We’ll do a DFS (depth-first search):
1. Start at root.
2. Try both directions (pretend you’re starting left or right).
3. Recursively track:
    - Current direction (going left or right).
    - Current zigzag length so far.
4. Every time we step, update the global maximum.
5. If we can’t continue, we backtrack.

**Flow**

Let's see this in action with a tree:

Here are some zigzag paths:
- Start at `1`, go left to `2`, then right to `4`, then left to `5` = Length `3`
- Start at `3`, go right to `6`, then left to `7`, then right to `8` = Length `3`

Another example:

Possible ZigZags:
- From `1 → 2 → 4 → 6` (Left → Right → Left) → Length `3`
- From `1 → 3 → 5 → 7` (Right → Right → ❌ invalid, same direction twice) → must restart.
- From `3 → 5 → 7` works partially → Length `2`.

So longest = `3`

**Dry Run**

Take path `1 → 2 → 4 → 6`:
- Start Left from `1` → go left to `2` → Length = `1`.
- Switch direction → go right to `4` → Length = `2`.
- Switch direction → go left to `6` → Length = `3`.
- No more moves. Update `ans = 3`.

**The Big Idea**

Think of it like this: at every node, we can start fresh OR continue an existing zigzag pattern. We need to track:

1. **Current direction** we're supposed to go
2. **Current length** of our zigzag
3. **Maximum length** we've seen so far

**Algorithm Flow**

**Detailed Flow**

**Why this works?**

The key insight is that at every node, we have TWO choices:

1. **Continue the zigzag** - flip direction and increment length
2. **Start a new zigzag** - reset length to 1 but keep exploring

This ensures we don't miss any potential paths!

**Step-by-Step Example**

Let's trace through a simple tree:

**Starting with LEFT direction**

**Complexity Analysis**

**Time Complexity: $$O(n)$$**
- We visit each node exactly twice (once for each starting direction)
- Each visit does constant work
- Total: $$2n = O(n)$$

**Space Complexity: $$O(h)$$** where h is tree height
- Recursion stack depth equals tree height
- In worst case (skewed tree): $$O(n)$$
- In best case (balanced tree): $$O(log n)$$

**Test Cases**

**Test Case 1: Simple Zigzag**

**Test Case 2: Longer Path**

**Test Case 3: Single Node**

<!-- ## The Code 💻

 -->

**Key Insights**

1. **Direction matters**: We must alternate between left and right
2. **Fresh starts**: At every node, we can begin a new zigzag sequence
3. **Global tracking**: We keep track of the maximum across all possible paths
4. **Dual exploration**: Starting with both directions ensures completeness

<!-- The beauty of this solution is that it explores every possible zigzag path while maintaining optimal time complexity! 🚀 -->

_Explanation source: [original post](https://leetcode.com/problems/longest-zigzag-path-in-a-binary-tree/solutions/7184888/)_

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 */
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class Solution1372_LongestZigzagPathInABinaryTree_Approach2 {
    private int ans = 0;

    public int longestZigZag(TreeNode root) {
        dfs(root, true, 0);   // pretend start left
        dfs(root, false, 0);  // pretend start right
        return ans;
    }

    private void dfs(TreeNode node, boolean goLeft, int length) {
        if (node == null) return;

        // update max
        ans = Math.max(ans, length);

        if (goLeft) {
            // continue zigzag by going left (next turn will be right)
            dfs(node.left, false, length + 1);
            // restart fresh from right
            dfs(node.right, true, 1);
        } else {
            dfs(node.right, true, length + 1);
            dfs(node.left, false, 1);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1372_LongestZigzagPathInABinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1372_longest_zigzag_path_in_a_binary_tree/java/Solution1372_LongestZigzagPathInABinaryTree_Approach1Test.java)
- [`Solution1372_LongestZigzagPathInABinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1372_longest_zigzag_path_in_a_binary_tree/java/Solution1372_LongestZigzagPathInABinaryTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
