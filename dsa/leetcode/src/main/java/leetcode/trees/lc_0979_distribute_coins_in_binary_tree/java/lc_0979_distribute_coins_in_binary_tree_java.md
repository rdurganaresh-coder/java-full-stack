<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #979 — Distribute Coins in Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Binary Tree, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#979** | 🟡 Medium | Tree, Depth-First Search, Binary Tree, DP on Trees | [`Solution0979_DistributeCoinsInBinaryTree.java`](./Solution0979_DistributeCoinsInBinaryTree.java) | [Open Problem](https://leetcode.com/problems/distribute-coins-in-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary tree with `n` nodes where each `node` in the tree has `node.val` coins. There are `n` coins in total throughout the whole tree.

In one move, we may choose two adjacent nodes and move one coin from one node to another. A move may be from parent to child, or from child to parent.

Return _the**minimum** number of moves required to make every node have **exactly** one coin_.

**Example 1:**

![](./images/lc_0979_distribute_coins_in_binary_tree_img1.png)
    
    
    **Input:** root = [3,0,0]
    **Output:** 2
    **Explanation:** From the root of the tree, we move one coin to its left child, and one coin to its right child.
    

**Example 2:**

![](./images/lc_0979_distribute_coins_in_binary_tree_img2.png)
    
    
    **Input:** root = [0,3,0]
    **Output:** 3
    **Explanation:** From the left child of the root, we move two coins to the root [taking two moves]. Then, we move one coin from the root of the tree to the right child.
    

**Constraints:**

  * The number of nodes in the tree is `n`.
  * `1 <= n <= 100`
  * `0 <= Node.val <= n`
  * The sum of all `Node.val` is `n`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0979_DistributeCoinsInBinaryTree.java`](./Solution0979_DistributeCoinsInBinaryTree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**[Github Repo for Leetcode Solution](https://github.com/csiitian/leetcode-solution/tree/main)**

You should star this repo, if you really like this post. Because I have written for various questions.
**[Leetcode Group](https://www.instagram.com/direct/t/7028435050599250/)**

**[Subscribe to Our Channel ( Target 1k )](https://www.youtube.com/channel/UCuxmikkhqbmBOUVxf-61hxw)**

---
**Interviewer and Interviewee Discussion**

**Interviewer**

You are given the root of a binary tree with `n` nodes where each node has some coins. There are exactly `n` coins in total throughout the whole tree. In one move, you can choose two adjacent nodes and move one coin from one to the other. A move may be from parent to child, or from child to parent. Your task is to find the minimum number of moves required to make every node have exactly one coin.

Here is an example:

Do you have any initial thoughts on how to approach this problem?

**Interviewee**

Yes, I do. Initially, we can consider a brute-force approach to understand the nature of the problem. Later, we can look into optimizing it.

**Brute Force Approach**

**Interviewee**

Let\'s start with the brute-force approach. In this problem, we need to ensure that every node ends up with exactly one coin. A simple, yet inefficient way to solve the problem would be to simulate the process by iterating multiple passes until every node is balanced.

**Steps**

1. For each node, check if it has more (or fewer) than one coin.
2. If a node has excess coins, try to move them to adjacent nodes.
3. Count every move.
4. Repeat the process until all nodes have exactly one coin.

**Interviewer**

What would the time and space complexity of this brute-force approach be?

**Interviewee**

The brute-force approach would likely have a high time complexity because in the worst-case we might need to iteratively inspect each node and perform moves until all nodes are balanced. Specifically, the time complexity could be O(n^2) due to possibly rechecking nodes multiple times.

The space complexity would be O(n) since we need storage proportional to the number of nodes to keep track of the coins distribution.

**Optimized Approach**

**Interviewee**

To optimize, we can use Depth-First Search (DFS) to compute a more efficient solution. The idea is to treat moving coins in the tree as a flow problem where coins are transferred within the constraints until the nodes are balanced.

**Optimized Steps**

1. Perform a DFS traversal of the tree.
2. For each node, calculate the excess or deficit coins after considering its sub-tree.
3. The total moves required will be the sum of absolute values of excess/deficit transferred to/from child nodes.

**Interviewer**

Can you explain this with a drawing?

**Drawing Explanation**

Let\'s use the example root = [3, 0, 0]:

- Starting at the root (node 3), it has 2 excess coins to be distributed: 3 - 1 = 2.
- From node 3, it could move these 2 coins to its children (1 coin to each child).

Here, we\'ll need exactly 2 moves:
- 1 move to transfer a coin to the left child.
- 1 move to transfer a coin to the right child.

**Interviewer**

What are the time and space complexities for this optimized approach?

**Interviewee**

The time complexity is O(n) since we perform a single DFS traversal through the tree, visiting each node exactly once.

The space complexity is O(h) where h is the height of the tree, due to the recursive call stack. In the worst case for a skewed tree, this can be O(n). For a balanced tree, it would be O(log n).

**Interviewer**

Okay, that sounds good. So, we can summarize that using a DFS traversal method is both time and space efficient for this problem.

Shall we move on to writing the actual code?

**Interviewee**

Sure! Here\'s a possible code implementation for the optimized approach:

This code uses a DFS method to calculate and move excess coins efficiently.
Sure! Here\'s the implementation of the `distributeCoins` function in various languages, along with the time and space complexity comments.

**C++**

**Java**

**Python**

**Python 3**

**C**

**C**

**JavaScript**

**TypeScript**

**PHP**

**Swift**

**Kotlin**

**Dart**

**Go**

**Ruby**

**Scala**

**Rust**

**Racket**

**Closing Statement**

In our discussion, we tackled the problem of balancing coins in a binary tree to ensure each node contains exactly one coin with the minimum number of moves. We began by understanding the nature of the problem and explored a potential brute-force approach. However, we quickly moved on to an optimized solution using Depth-First Search (DFS). This allowed us to efficiently compute the minimum moves required by taking advantage of recursive traversal and balancing excess coins at each subtree level.

The optimized solution demonstrated a significant improvement in both time complexity, which is linear O(n), as well as space complexity, which is dependent on the tree\'s height O(h). We also implemented this solution in various programming languages, ensuring a comprehensive understanding of the approach across different contexts.

**Similar Questions**

1. **Binary Tree Maximum Path Sum**
   - _Given a binary tree, find the maximum path sum. The path may start and end at any node in the tree._

2. **Sum Root to Leaf Numbers**
   - _Given a binary tree containing digits from 0-9 only, each root-to-leaf path could represent a number. Find the total sum of all root-to-leaf numbers._

3. **Binary Tree Tilt**
   - _Given a binary tree, return the tilt of the whole tree.
   The tilt of a tree node is defined as the absolute difference between the sum of all left subtree node values and the sum of all right subtree node values. Null nodes are treated as sum 0._

4. **Serialize and Deserialize Binary Tree**
   - _Design an algorithm to serialize and deserialize a binary tree. Serialization is the process of converting a data structure or object into a sequence of bits so that it can be stored in a file or memory buffer. Deserialization is the reverse process._

5. **Flatten Binary Tree to Linked List**
   - _Given a binary tree, flatten it into a linked list in place. After flattening, the left of each node should point to null and the right should contain the next node of the pre-order traversal._

6. **Lowest Common Ancestor of a Binary Tree**
   - _Given a binary tree, find the lowest common ancestor (LCA) of two given nodes in the tree._

These problems, much like our main discussion topic, require deep traversal techniques and a solid understanding of tree data structures and recursion. Solving these problems will further strengthen your grasp on various binary tree-based algorithms.

_Explanation source: [original post](https://leetcode.com/problems/distribute-coins-in-binary-tree/solutions/5172479/)_

```java
import java.util.*;

public class Solution0979_DistributeCoinsInBinaryTree {

    private int moves;

    public int distributeCoins(TreeNode root) {
        moves = 0;
        dfs(root);
        return moves;
    }

    private int dfs(TreeNode current) {
        if (current == null) return 0;

        // Calculate the coins each subtree has available to exchange
        int leftCoins = dfs(current.left);
        int rightCoins = dfs(current.right);

        // Add the total number of exchanges to moves
        moves += Math.abs(leftCoins) + Math.abs(rightCoins);

        // The number of coins current has available to exchange
        return (current.val - 1) + leftCoins + rightCoins;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0979_DistributeCoinsInBinaryTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0979_distribute_coins_in_binary_tree/java/Solution0979_DistributeCoinsInBinaryTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
