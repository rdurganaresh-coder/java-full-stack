<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1302 — Deepest Leaves Sum

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1302** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution1302_DeepestLeavesSum.java`](./Solution1302_DeepestLeavesSum.java) | [Open Problem](https://leetcode.com/problems/deepest-leaves-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the sum of values of its deepest leaves_. 

**Example 1:**

![](./images/lc_1302_deepest_leaves_sum_img1.png)
    
    
    **Input:** root = [1,2,3,4,5,null,6,7,null,null,null,null,8]
    **Output:** 15
    

**Example 2:**
    
    
    **Input:** root = [6,7,8,2,7,1,3,9,null,1,4,null,null,null,5]
    **Output:** 19
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `1 <= Node.val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1302_DeepestLeavesSum.java`](./Solution1302_DeepestLeavesSum.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

When asked to find information about a particular row of a **binary tree**, the normal thought is to use a **breadth-first search** (**BFS**) approach. A BFS approach usually involves the use of a **queue** data structure (**q**) so that we deal with the nodes of the tree in the proper order.

The trick is to deal with a single row at a time by making note of the length of the queue (**qlen**) when we start the row. Once we\'ve processed that many nodes, we know we\'ve just finished the current row and any remaining entries in **q** are from the next row. This can be accomplished easily with a nested loop.

In this case, processing a node simply means accumulating the running total (**ans**) for the row and then moving any children of the node onto the end of the queue.

When we start a new row, we can reset **ans** back to **0**, and then just keep processing rows until **q** is empty. The last value of **ans** should be our final answer, so we should **return ans**.

***Alternately***, we can use a **depth-first search** (**DFS**) approach with **recursion** to traverse the binary tree. If we pass the row depth (**lvl**) as an argument to our recursive function (**dfs**), we can use it to update the values in an array of row sums (**sums**) by using **lvl** as an index (**sums[lvl]**). Then we can simply **return** the last value of **sums** as our answer.

---

**Javascript Code w/ BFS**

---

**Javascript Code w/ Recursive DFS**

---

**Python Code w/ BFS**

---

**Python Code w/ Recursive DFS**

---

**Java Code w/ BFS**

---

**Java Code w/ Recursive DFS**

---

**C++ Code w/ BFS**

---

**C++ Code w/ Recursive DFS**

_Explanation source: [original post](https://leetcode.com/problems/deepest-leaves-sum/solutions/1152922/)_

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
public class Solution1302_DeepestLeavesSum {
    public int deepestLeavesSum(TreeNode root) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1302_DeepestLeavesSumTest.java`](../../../../../../test/java/leetcode/trees/lc_1302_deepest_leaves_sum/java/Solution1302_DeepestLeavesSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
