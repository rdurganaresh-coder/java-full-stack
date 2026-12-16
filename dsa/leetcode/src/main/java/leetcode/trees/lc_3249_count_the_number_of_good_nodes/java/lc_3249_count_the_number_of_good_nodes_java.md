<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3249 — Count the Number of Good Nodes

### *Trees & Tries · Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3249** | 🟡 Medium | Tree, Depth-First Search | [`Solution3249_CountTheNumberOfGoodNodes.java`](./Solution3249_CountTheNumberOfGoodNodes.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-good-nodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an **undirected** tree with `n` nodes labeled from `0` to `n - 1`, and rooted at node `0`. You are given a 2D integer array `edges` of length `n - 1`, where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

A node is **good** if all the subtrees rooted at its children have the same size.

Return the number of **good** nodes in the given tree.

A **subtree** of `treeName` is a tree consisting of a node in `treeName` and all of its descendants.

**Example 1:**

**Input:** edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]]

**Output:** 7

**Explanation:**

![](./images/lc_3249_count_the_number_of_good_nodes_img1.png)

All of the nodes of the given tree are good.

**Example 2:**

**Input:** edges = [[0,1],[1,2],[2,3],[3,4],[0,5],[1,6],[2,7],[3,8]]

**Output:** 6

**Explanation:**

![](./images/lc_3249_count_the_number_of_good_nodes_img2.png)

There are 6 good nodes in the given tree. They are colored in the image above.

**Example 3:**

**Input:** edges = [[0,1],[1,2],[1,3],[1,4],[0,5],[5,6],[6,7],[7,8],[0,9],[9,10],[9,12],[10,11]]

**Output:** 12

**Explanation:**

![](./images/lc_3249_count_the_number_of_good_nodes_img3.jpg)

All nodes except node 9 are good.

**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * The input is generated such that `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3249_CountTheNumberOfGoodNodes.java`](./Solution3249_CountTheNumberOfGoodNodes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

1. **Construct the Tree:** Build a bidirectional adjacency list from the edges array.
2. **DFS Traversal:** Perform a depth-first search to calculate the number of children for each node and store these values in the size vector.
3. **Evaluate Good Nodes:** Iterate through all the nodes from ***0** to **n -1*** to determine if all their child nodes have the same size.

    - Consider only the child nodes. If the size of a neighboring node is less than the size of the current node, it indicates that it is a child node.

    - Initialize the previous size variable to negative one. For each child, if the previous size is not negative one and the current child\'s size is different from the previous size, exit the loop. This means the current node is not a good node because its children do not all have the same size.
4. **Return the Result:** Finally, return the total count of good nodes.
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(V + E)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(V + E)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-good-nodes/solutions/5619445/)_

```java
import java.util.*;

public class Solution3249_CountTheNumberOfGoodNodes {
    public int countGoodNodes(int[][] edges) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3249_CountTheNumberOfGoodNodesTest.java`](../../../../../../test/java/leetcode/trees/lc_3249_count_the_number_of_good_nodes/java/Solution3249_CountTheNumberOfGoodNodesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
