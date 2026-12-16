<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #872 — Leaf-Similar Trees

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#872** | 🟢 Easy | Tree, Depth-First Search, Binary Tree | [`Solution0872_LeafSimilarTrees_Approach1.java`](./Solution0872_LeafSimilarTrees_Approach1.java) · [`Solution0872_LeafSimilarTrees_Approach2.java`](./Solution0872_LeafSimilarTrees_Approach2.java) | [Open Problem](https://leetcode.com/problems/leaf-similar-trees/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Consider all the leaves of a binary tree, from left to right order, the values of those leaves form a **leaf value sequence** _._

![](./images/lc_0872_leaf_similar_trees_img1.png)

For example, in the given tree above, the leaf value sequence is `(6, 7, 4, 9, 8)`.

Two binary trees are considered _leaf-similar_ if their leaf value sequence is the same.

Return `true` if and only if the two given trees with head nodes `root1` and `root2` are leaf-similar.

**Example 1:**

![](./images/lc_0872_leaf_similar_trees_img2.jpg)
    
    
    **Input:** root1 = [3,5,1,6,2,9,8,null,null,7,4], root2 = [3,5,1,6,7,4,2,null,null,null,null,null,null,9,8]
    **Output:** true
    

**Example 2:**

![](./images/lc_0872_leaf_similar_trees_img3.jpg)
    
    
    **Input:** root1 = [1,2,3], root2 = [1,3,2]
    **Output:** false
    

**Constraints:**

  * The number of nodes in each tree will be in the range `[1, 200]`.
  * Both of the given trees will have values in the range `[0, 200]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0872_LeafSimilarTrees_Approach1.java`](./Solution0872_LeafSimilarTrees_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

**To solve this problem, we need to compare the leaf values of two binary trees. The idea is to perform a depth-first traversal of each tree and collect the leaf values in order. Once we have the leaf values for both trees, we can compare the sequences to check if they are similar.**

---

**Approach**

**1. Define a `TreeNode` class to represent the nodes of the binary tree.**

**2. Implement a `Solution` class with a `leafSimilar` method to check if the leaf sequences are similar.**

**3. Define a recursive helper function `collect_leaf_values` that takes a tree node and a list to collect the leaf values.**

**4. In the helper function, if the current node is a leaf (has no left or right child), add its value to the list.**

**5. Recursively call the helper function for the left and right children of the current node.**

**6. Create empty lists `leaf_values1` and `leaf_values2` to store the leaf values of the two trees.**

**7. Use the helper function to collect leaf values for both trees.**

**8. Compare the two lists to check if the leaf sequences are similar.**

**9. Return the result.**

---

**Complexity**

- ## Time complexity:
**$$O(n)$$, where $$n$$ is the total number of nodes in both trees. We visit each node once during the depth-first traversal.**

- ## Space complexity:
**$$O(h1+h2)$$, where $$h1$$ and $$h2$$ are the heights of the two trees. The space complexity is determined by the recursion stack during the depth-first traversal.**

---

_Explanation source: [original post](https://leetcode.com/problems/leaf-similar-trees/solutions/4531517/)_

```java
import java.util.*;

public class Solution0872_LeafSimilarTrees_Approach1 {
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> leaves1 = new ArrayList();
        List<Integer> leaves2 = new ArrayList();
        dfs(root1, leaves1);
        dfs(root2, leaves2);
        return leaves1.equals(leaves2);
    }

    public void dfs(TreeNode node, List<Integer> leafValues) {
        if (node != null) {
            if (node.left == null && node.right == null)
                leafValues.add(node.val);
            dfs(node.left, leafValues);
            dfs(node.right, leafValues);
        }
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0872_LeafSimilarTrees_Approach2.java`](./Solution0872_LeafSimilarTrees_Approach2.java)

```java
import java.util.*;

public class Solution0872_LeafSimilarTrees_Approach2 {
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> ls1 = new ArrayList<>();
        ArrayList<Integer> ls2 = new ArrayList<>();
        tree(root1, ls1);
        tree(root2, ls2);
        return ls1.equals(ls2);
    }
    private void tree(TreeNode root, List<Integer> ls){
        if(root == null)
            return;
        if(root.left == null && root.right == null)
            ls.add(root.val);
        tree(root.left, ls);
        tree(root.right, ls);        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0872_LeafSimilarTrees_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0872_leaf_similar_trees/java/Solution0872_LeafSimilarTrees_Approach1Test.java)
- [`Solution0872_LeafSimilarTrees_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0872_leaf_similar_trees/java/Solution0872_LeafSimilarTrees_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
