<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #993 — Cousins in Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#993** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0993_CousinsInBinaryTree_Approach1.java`](./Solution0993_CousinsInBinaryTree_Approach1.java) · [`Solution0993_CousinsInBinaryTree_Approach2.java`](./Solution0993_CousinsInBinaryTree_Approach2.java) · [`Solution0993_CousinsInBinaryTree_Approach3.java`](./Solution0993_CousinsInBinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/cousins-in-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree with unique values and the values of two different nodes of the tree `x` and `y`, return `true` _if the nodes corresponding to the values_`x` _and_`y` _in the tree are**cousins** , or _`false` _otherwise._

Two nodes of a binary tree are **cousins** if they have the same depth with different parents.

Note that in a binary tree, the root node is at the depth `0`, and children of each depth `k` node are at the depth `k + 1`.

**Example 1:**

![](./images/lc_0993_cousins_in_binary_tree_img1.png)
    
    
    **Input:** root = [1,2,3,4], x = 4, y = 3
    **Output:** false
    

**Example 2:**

![](./images/lc_0993_cousins_in_binary_tree_img2.png)
    
    
    **Input:** root = [1,2,3,null,4,null,5], x = 5, y = 4
    **Output:** true
    

**Example 3:**

![](./images/lc_0993_cousins_in_binary_tree_img3.png)
    
    
    **Input:** root = [1,2,3,null,4], x = 2, y = 3
    **Output:** false
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 100]`.
  * `1 <= Node.val <= 100`
  * Each node has a **unique** value.
  * `x != y`
  * `x` and `y` are exist in the tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Breadth-First Search 🎯| Easiest Approach 🧠 | Java, Javascript, Python, C++ 🔥  — [`Solution0993_CousinsInBinaryTree_Approach1.java`](./Solution0993_CousinsInBinaryTree_Approach1.java)

#### 📝 Explanation

**Intuition**

Two nodes in a binary tree are **cousins** if:

1. They are on the **same depth/level**.
2. They have **different parents** (i.e., not siblings).

So, the problem reduces to checking **level equality** and **parent difference**.

---

**Approach**

1. Use a **DFS helper** to find a given node.
2. Implement a function `level(node, target, depth)` to find the depth of a node.
3. Implement a function `isSibling(node, x, y)` to check if two nodes share the same parent.
4. Finally, return **true** if nodes are on the same level but not siblings.

---

**Complexity**

* **Time Complexity:** `O(n)` — we may traverse the whole tree to find levels and sibling relations.
* **Space Complexity:** `O(h)` — recursion stack space, where `h` = height of the tree.

---

**Please Upvote ⬆️**

---

_Explanation source: [original post](https://leetcode.com/problems/cousins-in-binary-tree/solutions/7093366/)_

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
public class Solution0993_CousinsInBinaryTree_Approach1 {
    public boolean isCousins(TreeNode root, int x, int y) {
        TreeNode xx = findNode(root, x);
        TreeNode yy = findNode(root, y);

        return (
            (level(root, xx, 0) == level(root, yy, 0)) && 
            (!isSibling(root, xx, yy))
        );
    }

    private TreeNode findNode(TreeNode node, int x) {
        if (node == null) return null;
        if (node.val == x) return node;
        TreeNode n = findNode(node.left, x);
        if (n != null) return n;
        return findNode(node.right, x);
    }

    private boolean isSibling(TreeNode node, TreeNode x, TreeNode y) {
        if (node == null) return false;
        return (
            (node.left == x && node.right == y) || 
            (node.left == y && node.right == x) ||
            isSibling(node.left, x, y) || 
            isSibling(node.right, x, y)
        );
    }

    private int level(TreeNode node, TreeNode x, int lev) {
        if (node == null) return 0;
        if (node == x) return lev;
        int l = level(node.left, x, lev + 1);
        if (l != 0) return l;
        return level(node.right, x, lev + 1);
    }
}
```

### 💡 Approach 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏 — [`Solution0993_CousinsInBinaryTree_Approach2.java`](./Solution0993_CousinsInBinaryTree_Approach2.java)

#### 📝 Explanation

---

**Intuition**

Two nodes are cousins if:
1. They are on the same level in the tree.
2. They do not share the same parent.

By traversing the tree level-by-level (using BFS), we can check these conditions.

---

**Approach**

1. **Use BFS (Level Order Traversal):**
   - Traverse the tree level by level.
   - Keep track of nodes and their parents at each level.

2. **Check for Cousins:**
   - If `x` and `y` are found on the same level but have different parents, they are cousins.
   - If both nodes are found but have the same parent, they are not cousins.
   - If only one node is found at a level, they are not cousins.

---

**Complexity**

- **Time Complexity:** $$O(n)$$, where $$n$$ is the number of nodes in the tree, since we traverse each node once.
- **Space Complexity:** $$O(w)$$, where $$w$$ is the maximum width of the tree (number of nodes at the largest level), for the queue in BFS.

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/cousins-in-binary-tree/solutions/6284666/)_

```java
import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class Solution0993_CousinsInBinaryTree_Approach2 {
    public boolean isCousins(TreeNode root, int x, int y) {
        if (root == null) return false;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            boolean foundX = false, foundY = false;

            for (int i = 0; i < size; i++) {
                TreeNode current = queue.poll();

                // Check if x and y are siblings
                if (current.left != null && current.right != null) {
                    if ((current.left.val == x && current.right.val == y) ||
                        (current.left.val == y && current.right.val == x)) {
                        return false;
                    }
                }

                // Check for x and y at the current level
                if (current.left != null) {
                    queue.add(current.left);
                    if (current.left.val == x) foundX = true;
                    if (current.left.val == y) foundY = true;
                }

                if (current.right != null) {
                    queue.add(current.right);
                    if (current.right.val == x) foundX = true;
                    if (current.right.val == y) foundY = true;
                }
            }

            // If both are found at the same level and not siblings, they are cousins
            if (foundX && foundY) return true;

            // If one is found but not the other, they are not cousins
            if (foundX || foundY) return false;
        }

        return false;
    }
}
```

### 💡 Approach 3: [Beats 100% 🔥] | Easiest Explanation and Code🌳 | Java, Python, C++, JavaScript — [`Solution0993_CousinsInBinaryTree_Approach3.java`](./Solution0993_CousinsInBinaryTree_Approach3.java)

#### 📝 Explanation

**💡 Intuition**

Two nodes are cousins if:
- They are at the same depth.
- They have **different parents**.

To check this:
1. Find levels of both nodes.
2. Ensure they aren't siblings.

---

**🛠️ Approach**

- Use a recursive function to find each node.
- Use a separate function to check if they’re siblings (same parent).
- Another function computes the level of a node using DFS.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(h)$$ where $$h$$ is the height of the tree due to recursion stack

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/cousins-in-binary-tree/solutions/6901974/)_

```java
import java.util.*;

public class Solution0993_CousinsInBinaryTree_Approach3 {
    public boolean isCousins(TreeNode root, int x, int y) {
        TreeNode xx = findNode(root, x);
        TreeNode yy = findNode(root, y);

        if (isSiblings(root, xx.val, yy.val)) return false;

        return level(root, xx.val, 0) == level(root, yy.val, 0);
    }

    TreeNode findNode(TreeNode node, int val) {
        if (node == null) return null;
        if (node.val == val) return node;

        TreeNode left = findNode(node.left, val);
        if (left != null) return left;

        return findNode(node.right, val);
    }

    boolean isSiblings(TreeNode node, int x, int y) {
        if (node == null) return false;

        if (node.left != null && node.right != null) {
            if ((node.left.val == x && node.right.val == y) ||
                (node.left.val == y && node.right.val == x)) return true;
        }

        return isSiblings(node.left, x, y) || isSiblings(node.right, x, y);
    }

    int level(TreeNode node, int val, int l) {
        if (node == null) return 0;
        if (node.val == val) return l;

        int left = level(node.left, val, l + 1);
        if (left != 0) return left;

        return level(node.right, val, l + 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0993_CousinsInBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0993_cousins_in_binary_tree/java/Solution0993_CousinsInBinaryTree_Approach1Test.java)
- [`Solution0993_CousinsInBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0993_cousins_in_binary_tree/java/Solution0993_CousinsInBinaryTree_Approach2Test.java)
- [`Solution0993_CousinsInBinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0993_cousins_in_binary_tree/java/Solution0993_CousinsInBinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
