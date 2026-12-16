<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #563 — Binary Tree Tilt

### *Trees & Tries · Tree, Depth-First Search, Binary Tree, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#563** | 🟢 Easy | Tree, Depth-First Search, Binary Tree, DP on Trees | [`Solution0563_BinaryTreeTilt.java`](./Solution0563_BinaryTreeTilt.java) | [Open Problem](https://leetcode.com/problems/binary-tree-tilt/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the sum of every tree node's**tilt**._

The **tilt** of a tree node is the **absolute difference** between the sum of all left subtree node **values** and all right subtree node **values**. If a node does not have a left child, then the sum of the left subtree node **values** is treated as `0`. The rule is similar if the node does not have a right child.

**Example 1:**

![](./images/lc_0563_binary_tree_tilt_img1.jpg)
    
    
    **Input:** root = [1,2,3]
    **Output:** 1
    **Explanation:** 
    Tilt of node 2 : |0-0| = 0 (no children)
    Tilt of node 3 : |0-0| = 0 (no children)
    Tilt of node 1 : |2-3| = 1 (left subtree is just left child, so sum is 2; right subtree is just right child, so sum is 3)
    Sum of every tilt : 0 + 0 + 1 = 1
    

**Example 2:**

![](./images/lc_0563_binary_tree_tilt_img2.jpg)
    
    
    **Input:** root = [4,2,9,3,5,null,7]
    **Output:** 15
    **Explanation:** 
    Tilt of node 3 : |0-0| = 0 (no children)
    Tilt of node 5 : |0-0| = 0 (no children)
    Tilt of node 7 : |0-0| = 0 (no children)
    Tilt of node 2 : |3-5| = 2 (left subtree is just left child, so sum is 3; right subtree is just right child, so sum is 5)
    Tilt of node 9 : |0-7| = 7 (no left child, so sum is 0; right subtree is just right child, so sum is 7)
    Tilt of node 4 : |(3+5+2)-(9+7)| = |10-16| = 6 (left subtree values are 3, 5, and 2, which sums to 10; right subtree values are 9 and 7, which sums to 16)
    Sum of every tilt : 0 + 0 + 0 + 2 + 7 + 6 = 15
    

**Example 3:**

![](./images/lc_0563_binary_tree_tilt_img3.jpg)
    
    
    **Input:** root = [21,7,14,1,1,2,2,3,3]
    **Output:** 9
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `-1000 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0563_BinaryTreeTilt.java`](./Solution0563_BinaryTreeTilt.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intution:** The idea is to find the sum of left and rigt subtree at every node and and keep adding their absolute diffrence
Example:

Tilt of node 3 : |0-0| = 0 (no children)
Tilt of node 5 : |0-0| = 0 (no children)
Tilt of node 7 : |0-0| = 0 (no children)
Tilt of node 2 : |3-5| = 2
Tilt of node 9 : |0-7| = 7
Tilt of node 4 : |(3+5+2)-(9+7)| = |10-16| = 6

**Approach1: Brute Force(Finding Sum at every Node)**
**Explanation:** Find the sum of left subtree and right subtree using findSum function and take its absolute difference. So we will return the sum of absolute diff and leftSubtree tilt and right subtree tilt which will be your total tilt of the tree.

**Approach2: PostOrder Traversal**
**Explanation:** During PostOrder Traversal do both the work together, return the total sum and store the tilt value in a global variable.

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-tilt/solutions/1617355/)_

```java
import java.util.*;

public class Solution0563_BinaryTreeTilt {
    private int totalTilt = 0;

    protected int valueSum(TreeNode node) {
        if (node == null)
            return 0;

        int leftSum = this.valueSum(node.left);
        int rightSum = this.valueSum(node.right);
        int tilt = Math.abs(leftSum - rightSum);
        this.totalTilt += tilt;

        // return the sum of values starting from this node.
        return node.val + leftSum + rightSum;
    }

    public int findTilt(TreeNode root) {
        this.totalTilt = 0;
        this.valueSum(root);
        return this.totalTilt;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0563_BinaryTreeTiltTest.java`](../../../../../../test/java/leetcode/trees/lc_0563_binary_tree_tilt/java/Solution0563_BinaryTreeTiltTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
