<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #95 — Unique Binary Search Trees II

### *Trees & Tries · Dynamic Programming, Backtracking, Tree, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#95** | 🟡 Medium | Dynamic Programming, Backtracking, Tree, Binary Search Tree, Binary Tree | [`Solution0095_UniqueBinarySearchTreesIi_Approach1.java`](./Solution0095_UniqueBinarySearchTreesIi_Approach1.java) · [`Solution0095_UniqueBinarySearchTreesIi_Approach2.java`](./Solution0095_UniqueBinarySearchTreesIi_Approach2.java) · [`Solution0095_UniqueBinarySearchTreesIi_Approach3.java`](./Solution0095_UniqueBinarySearchTreesIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/unique-binary-search-trees-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _all the structurally unique**BST'** s (binary search trees), which has exactly _`n` _nodes of unique values from_ `1` _to_ `n`. Return the answer in **any order**.

**Example 1:**

![](./images/lc_0095_unique_binary_search_trees_ii_img1.jpg)
    
    
    **Input:** n = 3
    **Output:** [[1,null,2,null,3],[1,null,3,2],[2,1,3],[3,1,null,null,2],[3,2,null,1]]
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** [[1]]
    

**Constraints:**

  * `1 <= n <= 8`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0095_UniqueBinarySearchTreesIi_Approach1.java`](./Solution0095_UniqueBinarySearchTreesIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

This problem is a variant of the problem of [Unique Binary Search Trees][1].

I provided a solution along with explanation for the above problem, in the question ["DP solution in 6 lines with explanation"](https://leetcode.com/problems/unique-binary-search-trees/discuss/31666/DP-Solution-in-6-lines-with-explanation.-F(i-n)-G(i-1)-*-G(n-i))

It is intuitive to solve this problem by following the same algorithm. Here is the code in a divide-and-conquer style.

    public List<TreeNode> generateTrees(int n) {
    \treturn generateSubtrees(1, n);
    }

\tprivate List<TreeNode> generateSubtrees(int s, int e) {
\t\tList<TreeNode> res = new LinkedList<TreeNode>();
\t\tif (s > e) {
\t\t\tres.add(null); // empty tree
\t\t\treturn res;
\t\t}

\t\tfor (int i = s; i <= e; ++i) {
\t\t\tList<TreeNode> leftSubtrees = generateSubtrees(s, i - 1);
\t\t\tList<TreeNode> rightSubtrees = generateSubtrees(i + 1, e);

\t\t\tfor (TreeNode left : leftSubtrees) {
\t\t\t\tfor (TreeNode right : rightSubtrees) {
\t\t\t\t\tTreeNode root = new TreeNode(i);
\t\t\t\t\troot.left = left;
\t\t\t\t\troot.right = right;
\t\t\t\t\tres.add(root);
\t\t\t\t}
\t\t\t}
\t\t}
\t\treturn res;
\t}

  [1]: https://oj.leetcode.com/problems/unique-binary-search-trees/
  [2]: https://oj.leetcode.com/discuss/24282/dp-solution-in-6-lines-with-explanation-f-i-g-i-1-g-n-i

_Explanation source: [original post](https://leetcode.com/problems/unique-binary-search-trees-ii/solutions/31508/)_

```java
import java.util.*;

public class Solution0095_UniqueBinarySearchTreesIi_Approach1 {
    public List<TreeNode> allPossibleBST(
        int start,
        int end,
        Map<Pair<Integer, Integer>, List<TreeNode>> memo
    ) {
        List<TreeNode> res = new ArrayList<>();
        if (start > end) {
            res.add(null);
            return res;
        }
        if (memo.containsKey(new Pair<>(start, end))) {
            return memo.get(new Pair<>(start, end));
        }
        // Iterate through all values from start to end to construct left and right subtree recursively.
        for (int i = start; i <= end; ++i) {
            List<TreeNode> leftSubTrees = allPossibleBST(start, i - 1, memo);
            List<TreeNode> rightSubTrees = allPossibleBST(i + 1, end, memo);

            // Loop through all left and right subtrees and connect them to ith root.
            for (TreeNode left : leftSubTrees) {
                for (TreeNode right : rightSubTrees) {
                    TreeNode root = new TreeNode(i, left, right);
                    res.add(root);
                }
            }
        }
        memo.put(new Pair<>(start, end), res);
        return res;
    }

    public List<TreeNode> generateTrees(int n) {
        Map<Pair<Integer, Integer>, List<TreeNode>> memo = new HashMap<>();
        return allPossibleBST(1, n, memo);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0095_UniqueBinarySearchTreesIi_Approach2.java`](./Solution0095_UniqueBinarySearchTreesIi_Approach2.java)

```java
import java.util.*;

public class Solution0095_UniqueBinarySearchTreesIi_Approach2 {
    public List<TreeNode> generateTrees(int n) {
        List<List<List<TreeNode>>> dp = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            List<List<TreeNode>> innerList = new ArrayList<>(n + 1);
            for (int j = 0; j <= n; j++) {
                innerList.add(new ArrayList<>());
            }
            dp.add(innerList);
        }

        for (int i = 1; i <= n; i++) {
            dp.get(i).get(i).add(new TreeNode(i));
        }

        for (int numberOfNodes = 2; numberOfNodes <= n; numberOfNodes++) {
            for (int start = 1; start <= n - numberOfNodes + 1; start++) {
                int end = start + numberOfNodes - 1;
                for (int i = start; i <= end; i++) {
                    List<TreeNode> leftSubtrees = (i != start)
                        ? dp.get(start).get(i - 1)
                        : new ArrayList<>();
                    if (leftSubtrees.isEmpty()) {
                        leftSubtrees.add(null);
                    }
                    List<TreeNode> rightSubtrees = (i != end)
                        ? dp.get(i + 1).get(end)
                        : new ArrayList<>();
                    if (rightSubtrees.isEmpty()) {
                        rightSubtrees.add(null);
                    }

                    for (TreeNode left : leftSubtrees) {
                        for (TreeNode right : rightSubtrees) {
                            TreeNode root = new TreeNode(i, left, right);
                            dp.get(start).get(end).add(root);
                        }
                    }
                }
            }
        }
        return dp.get(1).get(n);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0095_UniqueBinarySearchTreesIi_Approach3.java`](./Solution0095_UniqueBinarySearchTreesIi_Approach3.java)

```java
import java.util.*;

public class Solution0095_UniqueBinarySearchTreesIi_Approach3 {
    public List<TreeNode> generateTrees(int n) {
        List<List<TreeNode>> dp = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            dp.add(new ArrayList<>());
        }
        dp.get(0).add(null);

        for (int numberOfNodes = 1; numberOfNodes <= n; numberOfNodes++) {
            for (int i = 1; i <= numberOfNodes; i++) {
                int j = numberOfNodes - i;
                for (TreeNode left : dp.get(i - 1)) {
                    for (TreeNode right : dp.get(j)) {
                        TreeNode root = new TreeNode(i, left, clone(right, i));
                        dp.get(numberOfNodes).add(root);
                    }
                }
            }
        }
        return dp.get(n);
    }

    private TreeNode clone(TreeNode node, int offset) {
        if (node == null) {
            return null;
        }
        TreeNode clonedNode = new TreeNode(node.val + offset);
        clonedNode.left = clone(node.left, offset);
        clonedNode.right = clone(node.right, offset);
        return clonedNode;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0095_UniqueBinarySearchTreesIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0095_unique_binary_search_trees_ii/java/Solution0095_UniqueBinarySearchTreesIi_Approach1Test.java)
- [`Solution0095_UniqueBinarySearchTreesIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0095_unique_binary_search_trees_ii/java/Solution0095_UniqueBinarySearchTreesIi_Approach2Test.java)
- [`Solution0095_UniqueBinarySearchTreesIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0095_unique_binary_search_trees_ii/java/Solution0095_UniqueBinarySearchTreesIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
