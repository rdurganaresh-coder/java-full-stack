<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #107 — Binary Tree Level Order Traversal II

### *Trees & Tries · Tree, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#107** | 🟡 Medium | Tree, Breadth-First Search, Binary Tree | [`Solution0107_BinaryTreeLevelOrderTraversalIi_Approach1.java`](./Solution0107_BinaryTreeLevelOrderTraversalIi_Approach1.java) · [`Solution0107_BinaryTreeLevelOrderTraversalIi_Approach2.java`](./Solution0107_BinaryTreeLevelOrderTraversalIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/binary-tree-level-order-traversal-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the bottom-up level order traversal of its nodes' values_. (i.e., from left to right, level by level from leaf to root).

**Example 1:**

![](./images/lc_0107_binary_tree_level_order_traversal_ii_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** [[15,7],[9,20],[3]]
    

**Example 2:**
    
    
    **Input:** root = [1]
    **Output:** [[1]]
    

**Example 3:**
    
    
    **Input:** root = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 2000]`.
  * `-1000 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 92%🔥] | Using BFS🌳⬇️ | Java, Python, C++, JavaScript — [`Solution0107_BinaryTreeLevelOrderTraversalIi_Approach1.java`](./Solution0107_BinaryTreeLevelOrderTraversalIi_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

In normal level order traversal, we collect nodes level by level from top to bottom.
In this problem, we want to collect levels **from bottom to top**, which means we need to reverse the order.
Instead of reversing at the end, we can **insert each level at the beginning** of the result list.

---

**🛠️ Approach**

- Perform a standard BFS using a queue.
- For each level:
  - Traverse all nodes at that level.
  - Store values in a list.
- Instead of appending to the result, **insert each level at index 0** to build the bottom-up order directly.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(n)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-level-order-traversal-ii/solutions/6894527/)_

```java
import java.util.*;

public class Solution0107_BinaryTreeLevelOrderTraversalIi_Approach1 {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int level = queue.size();
            List<Integer> current = new ArrayList<>();

            for (int i = 0; i < level; i++) {
                TreeNode curr = queue.poll();
                current.add(curr.val);
                if (curr.left != null) queue.offer(curr.left);
                if (curr.right != null) queue.offer(curr.right);
            }

            res.add(0, current); // Insert at beginning
        }

        return res;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0107_BinaryTreeLevelOrderTraversalIi_Approach2.java`](./Solution0107_BinaryTreeLevelOrderTraversalIi_Approach2.java)

```java
import java.util.*;

//Same just reverse in the end.
//Reversing in the end is better than using add(0, E) in case of arraylist as it's an O(1) operation.

public class Solution0107_BinaryTreeLevelOrderTraversalIi_Approach2 {

    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) return ans;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode cur = q.poll();
                level.add(cur.val);
                if (cur.left != null) q.offer(cur.left);
                if (cur.right != null) q.offer(cur.right);
            }
            ans.add(level);
        }
        int i = 0, j = ans.size() - 1;
        //reverse the list
        Collections.reverse(ans);
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0107_BinaryTreeLevelOrderTraversalIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0107_binary_tree_level_order_traversal_ii/java/Solution0107_BinaryTreeLevelOrderTraversalIi_Approach1Test.java)
- [`Solution0107_BinaryTreeLevelOrderTraversalIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0107_binary_tree_level_order_traversal_ii/java/Solution0107_BinaryTreeLevelOrderTraversalIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
