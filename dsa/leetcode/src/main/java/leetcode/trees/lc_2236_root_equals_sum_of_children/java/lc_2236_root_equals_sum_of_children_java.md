<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2236 — Root Equals Sum of Children

### *Trees & Tries · Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2236** | 🟢 Easy | Tree, Binary Tree | [`Solution2236_RootEqualsSumOfChildren_Approach1.java`](./Solution2236_RootEqualsSumOfChildren_Approach1.java) · [`Solution2236_RootEqualsSumOfChildren_Approach2.java`](./Solution2236_RootEqualsSumOfChildren_Approach2.java) | [Open Problem](https://leetcode.com/problems/root-equals-sum-of-children/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a **binary tree** that consists of exactly `3` nodes: the root, its left child, and its right child.

Return `true` _if the value of the root is equal to the**sum** of the values of its two children, or _`false` _otherwise_.

**Example 1:**

![](./images/lc_2236_root_equals_sum_of_children_img1.png)
    
    
    **Input:** root = [10,4,6]
    **Output:** true
    **Explanation:** The values of the root, its left child, and its right child are 10, 4, and 6, respectively.
    10 is equal to 4 + 6, so we return true.
    

**Example 2:**

![](./images/lc_2236_root_equals_sum_of_children_img2.png)
    
    
    **Input:** root = [5,3,1]
    **Output:** false
    **Explanation:** The values of the root, its left child, and its right child are 5, 3, and 1, respectively.
    5 is not equal to 3 + 1, so we return false.
    

**Constraints:**

  * The tree consists only of the root, its left child, and its right child.
  * `-100 <= Node.val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest One Liner Solution In All Languages!!! Must Check Out!!! — [`Solution2236_RootEqualsSumOfChildren_Approach1.java`](./Solution2236_RootEqualsSumOfChildren_Approach1.java)

#### 📝 Explanation

**Intuition**

- The problem requires us to check whether the value of the root node is equal to the sum of its two child nodes. Since the tree has only three nodes (**root, left child, and right child**), we can directly compare these values **without recursion** or **complex traversal**.

**Approach**

1. Access the value of the root node.
1. Access the values of the left and right child nodes.
1. Compare the root's value with the sum of its left and right child node values.
1. Return true if they are equal, otherwise false.

**Complexity**

- Time complexity: $$O(1)$$
  No traversal is needed; only direct comparisons of the three nodes.

- Space complexity: $$O(1)$$
No extra data structures are used.

_Explanation source: [original post](https://leetcode.com/problems/root-equals-sum-of-children/solutions/6295151/)_

```java
import java.util.*;

public class Solution2236_RootEqualsSumOfChildren_Approach1 {
    public boolean checkTree(TreeNode root) {
        return root.val == root.left.val + root.right.val;
    }
}
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution2236_RootEqualsSumOfChildren_Approach2.java`](./Solution2236_RootEqualsSumOfChildren_Approach2.java)

#### 📝 Explanation

**Intuition**

Looking at this problem, I need to verify if the root node's value equals the sum of its two children's values. Since the tree only has three nodes (root and two children), this is a straightforward comparison - just check if root.val equals left child's value plus right child's value.

**Approach**

I'm using direct value comparison:
1. Extract the root node's value
2. Extract the left child's value
3. Extract the right child's value
4. Return whether root value equals the sum of left and right values
5. Use a single return statement with the comparison

This is a simple one-level tree check with no recursion needed since we only care about the root and its immediate children.

**Complexity**

- Time complexity: $$O(1)$$
  We only access three nodes and perform one addition and one comparison, all constant-time operations.

- Space complexity: $$O(1)$$
  We only store three integer values regardless of input, using constant space.

_Explanation source: [original post](https://leetcode.com/problems/root-equals-sum-of-children/solutions/7454880/)_

```java
import java.util.*;

public class Solution2236_RootEqualsSumOfChildren_Approach2 {
    public boolean checkTree(TreeNode root) {
        int root_val = root.val;
        int left_val = root.left.val;
        int right_val = root.right.val;

        return root_val == (left_val + right_val);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2236_RootEqualsSumOfChildren_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2236_root_equals_sum_of_children/java/Solution2236_RootEqualsSumOfChildren_Approach1Test.java)
- [`Solution2236_RootEqualsSumOfChildren_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2236_root_equals_sum_of_children/java/Solution2236_RootEqualsSumOfChildren_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
