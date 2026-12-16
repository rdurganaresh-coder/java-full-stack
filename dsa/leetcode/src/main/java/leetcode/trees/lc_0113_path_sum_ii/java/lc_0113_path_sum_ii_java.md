<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #113 — Path Sum II

### *Trees & Tries · Backtracking, Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#113** | 🟡 Medium | Backtracking, Tree, Depth-First Search, Binary Tree | [`Solution0113_PathSumIi.java`](./Solution0113_PathSumIi.java) | [Open Problem](https://leetcode.com/problems/path-sum-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree and an integer `targetSum`, return _all**root-to-leaf** paths where the sum of the node values in the path equals _`targetSum` _. Each path should be returned as a list of the node**values** , not node references_.

A **root-to-leaf** path is a path starting from the root and ending at any leaf node. A **leaf** is a node with no children.

**Example 1:**

![](./images/lc_0113_path_sum_ii_img1.jpg)
    
    
    **Input:** root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
    **Output:** [[5,4,11,2],[5,8,4,5]]
    **Explanation:** There are two paths whose sum equals targetSum:
    5 + 4 + 11 + 2 = 22
    5 + 8 + 4 + 5 = 22
    

**Example 2:**

![](./images/lc_0113_path_sum_ii_img2.jpg)
    
    
    **Input:** root = [1,2,3], targetSum = 5
    **Output:** []
    

**Example 3:**
    
    
    **Input:** root = [1,2], targetSum = 0
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 5000]`.
  * `-1000 <= Node.val <= 1000`
  * `-1000 <= targetSum <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 99.82%🔥] | Very Easy using DFS🚀| Java, Python, C++, JavaScript — [`Solution0113_PathSumIi.java`](./Solution0113_PathSumIi.java)

#### 📝 Explanation

**💡 Intuition**

We're finding **all paths** from root to leaf where the sum equals the target.
Use DFS with backtracking to explore each path and track the sum as we go down.

---

**🛠️ Approach**

- Use **recursive DFS**.
- Maintain:
  - `curSum` → sum along current path
  - `currentPath` → current nodes in path
- If a leaf node is reached and sum equals target → add to output.
- Backtrack by removing the last node after recursive calls.

---

**⏱️ Complexity**

- **Time:** $$O(n)$$
- **Space:** $$O(h)$$ (height of the tree)

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/path-sum-ii/solutions/6933884/)_

```java
import java.util.*;

public class Solution0113_PathSumIi {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> output = new ArrayList<>();
        dfs(root, targetSum, 0, output, new ArrayList<>());
        return output;
    }

    private void dfs(TreeNode root, int targetSum, int curSum,
                     List<List<Integer>> output, List<Integer> currentPath) {
        if (root == null) return;

        // Add current node's value to sum and path
        curSum += root.val;
        currentPath.add(root.val);

        // If it's a leaf and path sum equals target, add path to result
        if (root.left == null && root.right == null && curSum == targetSum) {
            output.add(new ArrayList<>(currentPath));
        }

        // Recur for children
        dfs(root.left, targetSum, curSum, output, currentPath);
        dfs(root.right, targetSum, curSum, output, currentPath);

        // Backtrack: remove current node
        currentPath.remove(currentPath.size() - 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0113_PathSumIiTest.java`](../../../../../../test/java/leetcode/trees/lc_0113_path_sum_ii/java/Solution0113_PathSumIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
