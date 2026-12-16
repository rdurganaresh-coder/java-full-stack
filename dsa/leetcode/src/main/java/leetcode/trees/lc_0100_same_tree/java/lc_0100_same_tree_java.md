<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #100 — Same Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#100** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0100_SameTree_Approach1.java`](./Solution0100_SameTree_Approach1.java) · [`Solution0100_SameTree_Approach2.java`](./Solution0100_SameTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/same-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the roots of two binary trees `p` and `q`, write a function to check if they are the same or not.

Two binary trees are considered the same if they are structurally identical, and the nodes have the same value.

**Example 1:**

![](./images/lc_0100_same_tree_img1.jpg)
    
    
    **Input:** p = [1,2,3], q = [1,2,3]
    **Output:** true
    

**Example 2:**

![](./images/lc_0100_same_tree_img2.jpg)
    
    
    **Input:** p = [1,2], q = [1,null,2]
    **Output:** false
    

**Example 3:**

![](./images/lc_0100_same_tree_img3.jpg)
    
    
    **Input:** p = [1,2,1], q = [1,1,2]
    **Output:** false
    

**Constraints:**

  * The number of nodes in both trees is in the range `[0, 100]`.
  * `-10^4 <= Node.val <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Find true cases — [`Solution0100_SameTree_Approach1.java`](./Solution0100_SameTree_Approach1.java)

#### 📝 Explanation

**Intuition**

Find true cases.

**Solution Video Link**

**[⭐️ 100. Same Tree video is available from here](https://youtu.be/tRFQ7p0ucUw)**

**You can understand my solution with visualization and I have more +450 including System Design videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

If we find a false case, we should return false, so let's focus on true cases.

I think we have two true cases.

---

⭐️ Points

1. both values at the same place are the same
2. both values at the same place are null

---

I believe the point 1 is easy to understand right? The point 2 is a case where we reach end of tree which is the next node of leaf nodes. In the example below, under `node 2` and `node 3`

If we find true cases, we move to the next node, if not, we should return false immediately.

Easy!😄
Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
`n` is the total number of nodes in the binary trees.

- Space complexity: $$O(h)$$ or$$ O(n)$$
`h` is height of deeper tree. That is average. In the worst case, $$O(n)$$ because of skewed tree.

**Step by step algorithm**

1. **Check if both trees are empty (both p and q are None):**

This condition checks if both `p` and `q` are `None`, indicating that both trees are empty. If this condition is met, it returns `True`, indicating that the trees are the same.

2. **Check if both trees are non-empty and have the same root value:**

If both `p` and `q` are non-empty and have the same root value, we recursively call the `isSameTree` function on their left and right subtrees. This recursive call checks if the left subtrees of `p` and `q` are the same and if the right subtrees of `p` and `q` are the same. If all these conditions are met, it returns `True`, indicating that the trees are the same.

3. **Return False if none of the above conditions are met:**

If none of the above conditions are met, it means that the trees are not the same, so it returns `False`.

This algorithm efficiently determines if two binary trees are the same by recursively comparing their structures and node values.

---

**Bonus**

Can you modify the solution codes? Here is another way to solve the question.

I changed the first condition.

from

to

If we use `or`, we have to check if both nodes are `null or not`. And if both nodes are `null`, we should return `true`, if not, return `false`.

The reason why we check `null` again is that if `p` is `null`, `not p` is `true`, so we don't know `q` is not null yet.

If we don't meet the first condition above, that means both nodes are not `null`, so just compare both values and go to `left` and `right`.

---

Thank you for reading my post.

⭐️ My previous video

_Explanation source: [original post](https://leetcode.com/problems/same-tree/solutions/6129568/)_

```java
import java.util.*;

public class Solution0100_SameTree_Approach1 {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        
        if (p != null && q != null && p.val == q.val) {
            return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
        }
        
        return false;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0100_SameTree_Approach2.java`](./Solution0100_SameTree_Approach2.java)

```java
import java.util.*;

package java;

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
public class Solution0100_SameTree_Approach2 {

    public boolean isSameTree(TreeNode p, TreeNode q) {
        return dfs(p, q);
    }

    private boolean dfs(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        if (p.val != q.val) return false;

        boolean left = dfs(p.left, q.left);
        boolean right = dfs(p.right, q.right);

        return left && right;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0100_SameTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0100_same_tree/java/Solution0100_SameTree_Approach1Test.java)
- [`Solution0100_SameTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0100_same_tree/java/Solution0100_SameTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
