<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #96 — Unique Binary Search Trees

### *Trees & Tries · Math, Dynamic Programming, Tree, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#96** | 🟡 Medium | Math, Dynamic Programming, Tree, Binary Search Tree, Binary Tree | [`Solution0096_UniqueBinarySearchTrees.java`](./Solution0096_UniqueBinarySearchTrees.java) | [Open Problem](https://leetcode.com/problems/unique-binary-search-trees/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _the number of structurally unique**BST'** s (binary search trees) which has exactly _`n` _nodes of unique values from_ `1` _to_ `n`.

**Example 1:**

![](./images/lc_0096_unique_binary_search_trees_img1.jpg)
    
    
    **Input:** n = 3
    **Output:** 5
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= n <= 19`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0096_UniqueBinarySearchTrees.java`](./Solution0096_UniqueBinarySearchTrees.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The problem can be solved in a dynamic programming way. I\u2019ll explain the intuition and formulas in the following.

Given a sequence 1\u2026n, to construct a Binary Search Tree (BST) out of the sequence, we could enumerate each number i in the sequence, and use the number as the root, naturally, the subsequence 1\u2026(i-1) on its left side would lay on the left branch of the root, and similarly the right subsequence (i+1)\u2026n lay on the right branch of the root. We then can construct the subtree from the subsequence recursively. Through the above approach, we could ensure that the BST that we construct are all unique, since they have unique roots.

The problem is to calculate the number of unique BST. To do so, we need to define two functions:

`G(n)`: the number of unique BST for a sequence of length n.

`F(i, n), 1 <= i <= n`: the number of unique BST, where the number i is the root of BST, and the sequence ranges from 1 to n.

As one can see, `G(n)` is the actual function we need to calculate in order to solve the problem. And `G(n)` can be derived from `F(i, n)`, which at the end, would recursively refer to `G(n)`.

First of all, given the above definitions, we can see that the total number of unique BST `G(n)`, is the sum of BST `F(i)` using each number i as a root.
*i.e.*

    G(n) = F(1, n) + F(2, n) + ... + F(n, n).

Particularly, the bottom cases, there is only one combination to construct a BST out of a sequence of length 1 (only a root) or 0 (empty tree).
*i.e.*

    G(0)=1, G(1)=1.

Given a sequence 1\u2026n, we pick a number i out of the sequence as the root, then the number of unique BST with the specified root `F(i)`, is the cartesian product of the number of BST for its left and right subtrees. For example, `F(3, 7)`: the number of unique BST tree with number 3 as its root. To construct an unique BST out of the entire sequence [1, 2, 3, 4, 5, 6, 7] with 3 as the root, which is to say, we need to construct an unique BST out of its left subsequence [1, 2] and another BST out of the right subsequence [4, 5, 6, 7], and then combine them together (*i.e.* cartesian product). The tricky part is that we could consider the number of unique BST out of sequence [1,2] as `G(2)`, and the number of of unique BST out of sequence [4, 5, 6, 7] as `G(4)`. Therefore, `F(3,7) = G(2) * G(4)`.

*i.e.*

    F(i, n) = G(i-1) * G(n-i)\t1 <= i <= n

Combining the above two formulas, we obtain the recursive formula for `G(n)`. *i.e.*

    G(n) = G(0) * G(n-1) + G(1) * G(n-2) + \u2026 + G(n-1) * G(0)

In terms of calculation, we need to start with the lower number, since the value of `G(n)` depends on the values of `G(0) \u2026 G(n-1)`.

With the above explanation and formulas, here is the implementation in Java.

    public int numTrees(int n) {
      int [] G = new int[n+1];
      G[0] = G[1] = 1;

      for(int i=2; i<=n; ++i) {
        for(int j=1; j<=i; ++j) {
          G[i] += G[j-1] * G[i-j];
        }
\t  }
      return G[n];
    }

_Explanation source: [original post](https://leetcode.com/problems/unique-binary-search-trees/solutions/31666/)_

```java
import java.util.*;

public class Solution0096_UniqueBinarySearchTrees {
    public int numTrees(int n) {
        int[] numTree = new int[n+1];
        numTree[0] = numTree[1] = 1;

        for(int nodes = 2; nodes < n+1; nodes++){
            int total = 0;
            for(int root = 1; root < nodes+1; root++){
                int left = root - 1;
                int right = nodes - root;
                total += numTree[left] * numTree[right];
            }
            numTree[nodes] = total;
        }
        return numTree[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0096_UniqueBinarySearchTreesTest.java`](../../../../../../test/java/leetcode/trees/lc_0096_unique_binary_search_trees/java/Solution0096_UniqueBinarySearchTreesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
