<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1740 — Find Distance in a Binary Tree

### *Trees & Tries · Hash Table, Tree, Depth-First Search, Breadth-First Search, Binary Tree, Binary Lifting, Lowest Common Ancestor*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1740** | 🟡 Medium | Hash Table, Tree, Depth-First Search, Breadth-First Search, Binary Tree, Binary Lifting, Lowest Common Ancestor | [`Solution1740_FindDistanceInABinaryTree_Approach1.java`](./Solution1740_FindDistanceInABinaryTree_Approach1.java) · [`Solution1740_FindDistanceInABinaryTree_Approach2.java`](./Solution1740_FindDistanceInABinaryTree_Approach2.java) · [`Solution1740_FindDistanceInABinaryTree_Approach3.java`](./Solution1740_FindDistanceInABinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-distance-in-a-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/find-distance-in-a-binary-tree/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1740_FindDistanceInABinaryTree_Approach1.java`](./Solution1740_FindDistanceInABinaryTree_Approach1.java)

```java
import java.util.*;

public class Solution1740_FindDistanceInABinaryTree_Approach1 {

    public int findDistance(TreeNode root, int p, int q) {
        // Find the lowest common ancestor of p and q.
        TreeNode lca = findLCA(root, p, q);
        return depth(lca, p) + depth(lca, q);
    }

    // Function to find the LCA of the given nodes.
    private TreeNode findLCA(TreeNode root, int p, int q) {
        if (root == null || root.val == p || root.val == q) {
            return root;
        }
        TreeNode left = findLCA(root.left, p, q);
        TreeNode right = findLCA(root.right, p, q);
        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }

    // Function to find the depth of the node with respect to LCA.
    private int depth(TreeNode root, int target) {
        return depth(root, target, 0);
    }

    private int depth(TreeNode root, int target, int currentDepth) {
        // Node not found
        if (root == null) {
            return -1;
        }
        if (root.val == target) {
            return currentDepth;
        }

        // Check left subtree
        int leftDepth = depth(root.left, target, currentDepth + 1);
        if (leftDepth != -1) {
            return leftDepth;
        }

        // If not in left subtree, it is guaranteed to be in right subtree
        return depth(root.right, target, currentDepth + 1);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1740_FindDistanceInABinaryTree_Approach2.java`](./Solution1740_FindDistanceInABinaryTree_Approach2.java)

```java
import java.util.*;

public class Solution1740_FindDistanceInABinaryTree_Approach2 {

    public int findDistance(TreeNode root, int p, int q) {
        TreeNode lca = findLCA(root, p, q);
        if (lca == null) {
            return -1;
        }

        Queue<TreeNode> bfs = new LinkedList<>();
        bfs.add(lca);
        int distance = 0, depth = 0;
        boolean foundp = false, foundq = false;

        while ((bfs.size() > 0) & ((foundp == false) | (foundq == false))) {
            int size = bfs.size();

            for (int i = 0; i < size; ++i) {
                TreeNode front = bfs.poll();
                if (front.val == p) {
                    distance += depth;
                    foundp = true;
                }
                if (front.val == q) {
                    distance += depth;
                    foundq = true;
                }
                if (front.left != null) {
                    bfs.add(front.left);
                }
                if (front.right != null) {
                    bfs.add(front.right);
                }
            }
            depth++;
        }

        return distance;
    }

    private TreeNode findLCA(TreeNode root, int p, int q) {
        if (root == null) {
            return null;
        }
        if ((root.val == p) | (root.val == q)) {
            return root;
        }

        TreeNode left = findLCA(root.left, p, q);
        TreeNode right = findLCA(root.right, p, q);

        if (left != null && right != null) {
            return root;
        }
        return (left != null) ? left : right;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1740_FindDistanceInABinaryTree_Approach3.java`](./Solution1740_FindDistanceInABinaryTree_Approach3.java)

```java
import java.util.*;

public class Solution1740_FindDistanceInABinaryTree_Approach3 {

    public int findDistance(TreeNode root, int p, int q) {
        return distance(root, p, q, 0);
    }

    // Helper function
    private int distance(TreeNode root, int p, int q, int depth) {
        if (root == null || p == q) {
            return 0;
        }

        // If either p or q is found, calculate the retDistance as the maximum
        // of depth and retDistance value for left and right subtrees.
        if (root.val == p || root.val == q) {
            int left = distance(root.left, p, q, 1);
            int right = distance(root.right, p, q, 1);

            return (left > 0 || right > 0) ? Math.max(left, right) : depth;
        }

        // Otherwise, calculate the retDistance as sum of retDistance of left
        // and right subtree.
        int left = distance(root.left, p, q, depth + 1);
        int right = distance(root.right, p, q, depth + 1);
        int retDistance = left + right;

        // If current node is the LCA, subtract twice of depth.
        if (left != 0 && right != 0) {
            retDistance -= 2 * depth;
        }

        return retDistance;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1740_FindDistanceInABinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1740_find_distance_in_a_binary_tree/java/Solution1740_FindDistanceInABinaryTree_Approach1Test.java)
- [`Solution1740_FindDistanceInABinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1740_find_distance_in_a_binary_tree/java/Solution1740_FindDistanceInABinaryTree_Approach2Test.java)
- [`Solution1740_FindDistanceInABinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1740_find_distance_in_a_binary_tree/java/Solution1740_FindDistanceInABinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
