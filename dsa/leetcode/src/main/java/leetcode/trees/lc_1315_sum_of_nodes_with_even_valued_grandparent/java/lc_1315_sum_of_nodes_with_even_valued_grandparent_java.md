<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1315 — Sum of Nodes with Even-Valued Grandparent

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1315** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach1.java`](./Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach1.java) · [`Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach2.java`](./Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach2.java) | [Open Problem](https://leetcode.com/problems/sum-of-nodes-with-even-valued-grandparent/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the sum of values of nodes with an**even-valued grandparent**_. If there are no nodes with an **even-valued grandparent** , return `0`.

A **grandparent** of a node is the parent of its parent if it exists.

**Example 1:**

![](./images/lc_1315_sum_of_nodes_with_even_valued_grandparent_img1.jpg)
    
    
    **Input:** root = [6,7,8,2,7,1,3,9,null,1,4,null,null,null,5]
    **Output:** 18
    **Explanation:** The red nodes are the nodes with even-value grandparent while the blue nodes are the even-value grandparents.
    

**Example 2:**

![](./images/lc_1315_sum_of_nodes_with_even_valued_grandparent_img2.jpg)
    
    
    **Input:** root = [1]
    **Output:** 0
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `1 <= Node.val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach1.java`](./Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(log(n))$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-nodes-with-even-valued-grandparent/solutions/3097173/)_

```java
import java.util.*;

public class Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach1 {
    int solve(TreeNode root, int parent, int gParent) {
        if (root == null) {
            return 0;
        }
        
        // Iterate over the child with updated values of parent and grandparent.
        return solve(root.left, root.val, parent) 
                + solve(root.right, root.val, parent)
                + (gParent % 2 != 0 ? 0 : root.val);
    }

    public int sumEvenGrandparent(TreeNode root) {
        return solve(root, -1, -1);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach2.java`](./Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach2.java)

```java
import java.util.*;

public class Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach2 {
    int findVal(TreeNode root) {
        return root == null ? 0 : root.val;
    }
    
    public int sumEvenGrandparent(TreeNode root) {
        if (root == null) {
            return 0;
        }
        
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        
        int sum = 0;
        while (!q.isEmpty()) {
            TreeNode curr = q.remove();
            
            // If the node value is even, then Check the four grandchildren
            // And add the value.
            if (curr.val % 2 == 0) {
                if (curr.left != null) {
                    sum += findVal(curr.left.left) + findVal(curr.left.right);
                }
                if (curr.right != null) {
                    sum += findVal(curr.right.left) + findVal(curr.right.right);
                }
            }
            
            // Add the non-null child of the current node.
            if (curr.left != null) 
                q.add(curr.left);
            if (curr.right != null)
                q.add(curr.right);
        }
        
        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1315_sum_of_nodes_with_even_valued_grandparent/java/Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach1Test.java)
- [`Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1315_sum_of_nodes_with_even_valued_grandparent/java/Solution1315_SumOfNodesWithEvenValuedGrandparent_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
