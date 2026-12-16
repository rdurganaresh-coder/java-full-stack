<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2673 — Make Costs of Paths Equal in a Binary Tree

### *Trees & Tries · Array, Dynamic Programming, Greedy, Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2673** | 🟡 Medium | Array, Dynamic Programming, Greedy, Tree, Binary Tree | [`Solution2673_MakeCostsOfPathsEqualInABinaryTree.java`](./Solution2673_MakeCostsOfPathsEqualInABinaryTree.java) | [Open Problem](https://leetcode.com/problems/make-costs-of-paths-equal-in-a-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` representing the number of nodes in a **perfect binary tree** consisting of nodes numbered from `1` to `n`. The root of the tree is node `1` and each node `i` in the tree has two children where the left child is the node `2 * i` and the right child is `2 * i + 1`.

Each node in the tree also has a **cost** represented by a given **0-indexed** integer array `cost` of size `n` where `cost[i]` is the cost of node `i + 1`. You are allowed to **increment** the cost of **any** node by `1` **any** number of times.

Return _the**minimum** number of increments you need to make the cost of paths from the root to each **leaf** node equal_.

**Note** :

  * A **perfect binary tree** is a tree where each node, except the leaf nodes, has exactly 2 children.
  * The **cost of a path** is the sum of costs of nodes in the path.



**Example 1:**

![](./images/lc_2673_make_costs_of_paths_equal_in_a_binary_tree_img1.png)
    
    
    **Input:** n = 7, cost = [1,5,2,2,3,3,1]
    **Output:** 6
    **Explanation:** We can do the following increments:
    - Increase the cost of node 4 one time.
    - Increase the cost of node 3 three times.
    - Increase the cost of node 7 two times.
    Each path from the root to a leaf will have a total cost of 9.
    The total increments we did is 1 + 3 + 2 = 6.
    It can be shown that this is the minimum answer we can achieve.
    

**Example 2:**

![](./images/lc_2673_make_costs_of_paths_equal_in_a_binary_tree_img2.png)
    
    
    **Input:** n = 3, cost = [5,3,3]
    **Output:** 0
    **Explanation:** The two paths already have equal total costs, so no increments are needed.
    

**Constraints:**

  * `3 <= n <= 10^5`
  * `n + 1` is a power of `2`
  * `cost.length == n`
  * `1 <= cost[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2673_MakeCostsOfPathsEqualInABinaryTree.java`](./Solution2673_MakeCostsOfPathsEqualInABinaryTree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Solution: Bottom Up**

Bottom up iterate the whole tree.
For each node `i`, compare its two children `left` and `right`.
The smaller child needs to catch up the bigger child,
so we increment `res += abs(A[left] - A[right])`,
then we update `A[i] += max(A[left], A[right]`,
and `A[i]` present minimum cost from node `i` to any leaf.

We continue iterate the whole tree and finally return result `res`
<br>

**Complexity**

Time `O(n)`
Space `O(1)`

Actually space `O(n)`,
since needs to save result for each node,
I overwrite the input in the solutions.
DFS recursion requires only `O(logn)` space.
<br>

**Java**

**C++**

**Python**

<br>

**Follow up**

You are allowed to both **increment** or **decrement**
the cost of any node by 1 any number of times.
What the result now?

In the previous,
we only record the lower bound path value of each node,
now it will be a range.
If left path cost is 5,
and path cost is 10,
then we can make them equal in `[5, 10]`.

If left path cost is in range `[2,4]`,
and path cost is in range `[10, 15]`,
then we can make them equal in range `[4, 10]`,
extra steps is `10 - 4 = 6`

If left path cost is `[2, 10]`,
and path cost is `[4, 15]`,
then we can make them equal in `[4, 10]`,
no extra steps.

_Explanation source: [original post](https://leetcode.com/problems/make-costs-of-paths-equal-in-a-binary-tree/solutions/3494915/)_

```java
import java.util.*;

public class Solution2673_MakeCostsOfPathsEqualInABinaryTree {
    public int minIncrements(int n, int[] cost) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2673_MakeCostsOfPathsEqualInABinaryTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_2673_make_costs_of_paths_equal_in_a_binary_tree/java/Solution2673_MakeCostsOfPathsEqualInABinaryTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
