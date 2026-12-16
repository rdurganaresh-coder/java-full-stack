<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #938 — Range Sum of BST

### *Trees & Tries · Tree, Depth-First Search, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#938** | 🟢 Easy | Tree, Depth-First Search, Binary Search Tree, Binary Tree | [`Solution0938_RangeSumOfBst.java`](./Solution0938_RangeSumOfBst.java) | [Open Problem](https://leetcode.com/problems/range-sum-of-bst/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` node of a binary search tree and two integers `low` and `high`, return _the sum of values of all nodes with a value in the**inclusive** range _`[low, high]`.

**Example 1:**

![](./images/lc_0938_range_sum_of_bst_img1.jpg)
    
    
    **Input:** root = [10,5,15,3,7,null,18], low = 7, high = 15
    **Output:** 32
    **Explanation:** Nodes 7, 10, and 15 are in the range [7, 15]. 7 + 10 + 15 = 32.
    

**Example 2:**

![](./images/lc_0938_range_sum_of_bst_img2.jpg)
    
    
    **Input:** root = [10,5,15,3,7,13,18,1,null,6], low = 6, high = 10
    **Output:** 23
    **Explanation:** Nodes 6, 7, and 10 are in the range [6, 10]. 6 + 7 + 10 = 23.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 2 * 10^4]`.
  * `1 <= Node.val <= 10^5`
  * `1 <= low <= high <= 10^5`
  * All `Node.val` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0938_RangeSumOfBst.java`](./Solution0938_RangeSumOfBst.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Three similar recursive and one iterative methods, choose one you like.

**Method 1:**

The following are two more similar recursive codes.

**Method 2:**

**Method 3:**

**Method 4: Iterative version**

**Analysis:**

All 4 methods will DFS traverse all nodes in worst case, and if we count in the recursion trace space cost, the complexities are as follows:

**Time: O(n), space: O(h)**, where `n` is the number of total nodes, `h` is the height of the tree..

_Explanation source: [original post](https://leetcode.com/problems/range-sum-of-bst/solutions/192019/)_

```java
import java.util.*;

/*--------------------------
  Time Complexity: O(n)
  Space Complexity: O(n)
---------------------------*/  
public class Solution0938_RangeSumOfBst {
    public int rangeSumBST(TreeNode root, int low, int high) {
        if(root == null)
            return 0;
        if(root.val > high)
            return rangeSumBST(root.left, low, high);
        if(root.val < low)
            return rangeSumBST(root.right, low, high);
        return root.val + rangeSumBST(root.left, low, high) + rangeSumBST(root.right, low, high);    
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0938_RangeSumOfBstTest.java`](../../../../../../test/java/leetcode/trees/lc_0938_range_sum_of_bst/java/Solution0938_RangeSumOfBstTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
