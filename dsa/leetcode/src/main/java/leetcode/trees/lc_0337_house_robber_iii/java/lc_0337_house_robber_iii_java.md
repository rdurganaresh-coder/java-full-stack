<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #337 — House Robber III

### *Trees & Tries · Dynamic Programming, Tree, Depth-First Search, Binary Tree, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#337** | 🟡 Medium | Dynamic Programming, Tree, Depth-First Search, Binary Tree, DP on Trees | [`Solution0337_HouseRobberIii_Approach1.java`](./Solution0337_HouseRobberIii_Approach1.java) · [`Solution0337_HouseRobberIii_Approach2.java`](./Solution0337_HouseRobberIii_Approach2.java) | [Open Problem](https://leetcode.com/problems/house-robber-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The thief has found himself a new place for his thievery again. There is only one entrance to this area, called `root`.

Besides the `root`, each house has one and only one parent house. After a tour, the smart thief realized that all houses in this place form a binary tree. It will automatically contact the police if **two directly-linked houses were broken into on the same night**.

Given the `root` of the binary tree, return _the maximum amount of money the thief can rob**without alerting the police**_.

**Example 1:**

![](./images/lc_0337_house_robber_iii_img1.jpg)
    
    
    **Input:** root = [3,2,3,null,3,null,1]
    **Output:** 7
    **Explanation:** Maximum amount of money the thief can rob = 3 + 3 + 1 = 7.
    

**Example 2:**

![](./images/lc_0337_house_robber_iii_img2.jpg)
    
    
    **Input:** root = [3,4,5,1,3,null,1]
    **Output:** 9
    **Explanation:** Maximum amount of money the thief can rob = 4 + 5 = 9.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `0 <= Node.val <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: BEATS 100.00% runtime and 99.54% memory!🔥🔥🔥 Intuitive and efficient solution! 😎🤑 — [`Solution0337_HouseRobberIii_Approach1.java`](./Solution0337_HouseRobberIii_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
At each node, we can either rob it or don't rob it.

If we rob the node, we get $node.val$, but we can't rob the children of the node, but we can rob the children of the children (since they are not direct connections) 😈.

If we don't rob the node, we can rob both of its children 😈!
**Approach**

<!-- Describe your approach to solving the problem. -->
Using the intuition above, we take the max of both cases. But wait...🤔, the only recursive calls made are $rob(root.left)$ and $rob(root.right)$. That's because we store the value of $rob(node)$ in $node.val$ after we're done with that node, so we can get the value of, for example, $rob(node.left)$ by just getting $node.left.val$🔥. This makes our solution fast and memory efficient. Note: This is why we call $rob(root.left)$ and $rob(root.right)$ at the beginning.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$ since each node is visited once.
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$ since we don't use any auxillary collections.

_Explanation source: [original post](https://leetcode.com/problems/house-robber-iii/solutions/6529945/)_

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
public class Solution0337_HouseRobberIii_Approach1 {
    public int rob(TreeNode root) {
        if (root == null) {
            return 0;
        }
        rob(root.left);
        rob(root.right);
        int robThisNode = root.val;
        int dontRobThisNode = 0;
        if (root.left != null) {
            dontRobThisNode += root.left.val;
            if (root.left.left != null) {
                robThisNode += root.left.left.val;
            }
            if (root.left.right != null) {
                robThisNode += root.left.right.val;
            }
        }
        if (root.right != null) {
            dontRobThisNode += root.right.val;
            if (root.right.left != null) {
                robThisNode += root.right.left.val;
            }
            if (root.right.right != null) {
                robThisNode += root.right.right.val;
            }
        }
        root.val = Math.max(robThisNode, dontRobThisNode);
        return root.val;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0337_HouseRobberIii_Approach2.java`](./Solution0337_HouseRobberIii_Approach2.java)

```java
import java.util.*;

public class Solution0337_HouseRobberIii_Approach2 {
    public int[] dfs(TreeNode root){
        if(root == null) return new int[2];

        int []left = dfs(root.left);
        int []right = dfs(root.right);

        int []res = new int[2];

        res[0] = left[1] + right[1] + root.val; //with Root
        res[1] = Math.max(left[0], left[1]) + Math.max(right[0], right[1]); //without Root

        return res;
    }
    public int rob(TreeNode root) {
        int []ans = dfs(root);
        return Math.max(ans[0], ans[1]);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0337_HouseRobberIii_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0337_house_robber_iii/java/Solution0337_HouseRobberIii_Approach1Test.java)
- [`Solution0337_HouseRobberIii_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0337_house_robber_iii/java/Solution0337_HouseRobberIii_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
