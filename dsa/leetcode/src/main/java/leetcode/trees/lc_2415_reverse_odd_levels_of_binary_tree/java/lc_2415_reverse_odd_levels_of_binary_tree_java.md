<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2415 — Reverse Odd Levels of Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2415** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach1.java`](./Solution2415_ReverseOddLevelsOfBinaryTree_Approach1.java) · [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach2.java`](./Solution2415_ReverseOddLevelsOfBinaryTree_Approach2.java) · [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach3.java`](./Solution2415_ReverseOddLevelsOfBinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/reverse-odd-levels-of-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a **perfect** binary tree, reverse the node values at each **odd** level of the tree.

  * For example, suppose the node values at level 3 are `[2,1,3,4,7,11,29,18]`, then it should become `[18,29,11,7,4,3,1,2]`.



Return _the root of the reversed tree_.

A binary tree is **perfect** if all parent nodes have two children and all leaves are on the same level.

The **level** of a node is the number of edges along the path between it and the root node.

**Example 1:**

![](./images/lc_2415_reverse_odd_levels_of_binary_tree_img1.png)
    
    
    **Input:** root = [2,3,5,8,13,21,34]
    **Output:** [2,5,3,8,13,21,34]
    **Explanation:** 
    The tree has only one odd level.
    The nodes at level 1 are 3, 5 respectively, which are reversed and become 5, 3.
    

**Example 2:**

![](./images/lc_2415_reverse_odd_levels_of_binary_tree_img2.png)
    
    
    **Input:** root = [7,13,11]
    **Output:** [7,11,13]
    **Explanation:** 
    The nodes at level 1 are 13, 11, which are reversed and become 11, 13.
    

**Example 3:**
    
    
    **Input:** root = [0,1,2,0,0,0,0,1,1,1,1,2,2,2,2]
    **Output:** [0,2,1,0,0,0,0,2,2,2,2,1,1,1,1]
    **Explanation:** 
    The odd levels have non-zero values.
    The nodes at level 1 were 1, 2, and are 2, 1 after the reversal.
    The nodes at level 3 were 1, 1, 1, 1, 2, 2, 2, 2, and are 2, 2, 2, 2, 1, 1, 1, 1 after the reversal.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 2^14]`.
  * `0 <= Node.val <= 10^5`
  * `root` is a **perfect** binary tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach1.java`](./Solution2415_ReverseOddLevelsOfBinaryTree_Approach1.java)

```java
import java.util.*;

public class Solution2415_ReverseOddLevelsOfBinaryTree_Approach1 {

    public TreeNode reverseOddLevels(TreeNode root) {
        traverseDFS(root.left, root.right, 0);
        return root;
    }

    private void traverseDFS(
        TreeNode leftChild,
        TreeNode rightChild,
        int level
    ) {
        if (leftChild == null || rightChild == null) {
            return;
        }
        //If the current level is odd, swap the values of the children.
        if (level % 2 == 0) {
            int temp = leftChild.val;
            leftChild.val = rightChild.val;
            rightChild.val = temp;
        }

        traverseDFS(leftChild.left, rightChild.right, level + 1);
        traverseDFS(leftChild.right, rightChild.left, level + 1);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach2.java`](./Solution2415_ReverseOddLevelsOfBinaryTree_Approach2.java)

```java
import java.util.*;

public class Solution2415_ReverseOddLevelsOfBinaryTree_Approach2 {

    public TreeNode reverseOddLevels(TreeNode root) {
        if (root == null) {
            return null; // Return null if the tree is empty.
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root); // Start BFS with the root node.
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<TreeNode> currentLevelNodes = new ArrayList<>();

            // Process all nodes at the current level.
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                currentLevelNodes.add(node);

                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }

            // Reverse node values if the current level is odd.
            if (level % 2 == 1) {
                int left = 0, right = currentLevelNodes.size() - 1;
                while (left < right) {
                    int temp = currentLevelNodes.get(left).val;
                    currentLevelNodes.get(left).val = currentLevelNodes.get(
                        right
                    ).val;
                    currentLevelNodes.get(right).val = temp;
                    left++;
                    right--;
                }
            }

            level++;
        }

        return root; // Return the modified tree root.
    }
}
```

### 💡 Approach 3: ✅ 🔥 BEATS 100% PROOF🔥|| 💡 CONCISE CODE ✅ || 🌟 JAVA || 🧑‍💻 BEGINNER FREINDLY — [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach3.java`](./Solution2415_ReverseOddLevelsOfBinaryTree_Approach3.java)

#### 📝 Explanation

**📝 Proof**

---

---

**💡 Intuition**

---
<!-- Describe your first thoughts on how to solve this problem. -->
**In a perfect binary tree, each level is completely filled, and nodes on odd levels can be reversed symmetrically. By treating pairs of nodes (left and right subtrees) symmetrically at each level, we can swap their values efficiently without needing additional data structures.**

---

**🧠 Approach**

---
<!-- Describe your approach to solving the problem. -->
**1. Recursive Symmetric Traversal**

- Begin with the left and right children of the root.
- At each odd level, swap the values of the paired nodes.
- Recursively traverse further to reverse values in subtrees at the next odd levels.
**2. Base Case**

- Stop when either node is `null` (reached leaf level).
**3. Recursive Swapping**

- For a pair of nodes, swap their values if the current level is odd.
- Recursively call the function on their corresponding children (`node1.left` with `node2.right` and `node1.right` with `node2.left`).

---

**🌟 Complexity**

---
**1. Time complexity**

<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- $$O(n)$$, where `n` is the number of nodes, as each node is visited once.
---
**2. Space complexity**

<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- $$O(h)$$, where `h` is the height of the tree (logarithmic for a perfect binary tree) due to recursive stack usage.

---

**🏷️ Concept of Tags Used**

---
**1. Tree Traversal**

- Leveraging recursive symmetric traversal for odd-level nodes.
**2. Recursion**

- Efficiently navigating and processing nodes at odd levels.
**3. Binary Tree**

- Utilizing properties of perfect binary trees for symmetric traversal.

---

**📒 Code**

---

---

---

_Explanation source: [original post](https://leetcode.com/problems/reverse-odd-levels-of-binary-tree/solutions/6165758/)_

```java
import java.util.*;

public class Solution2415_ReverseOddLevelsOfBinaryTree_Approach3 {
    public TreeNode reverseOddLevels(TreeNode root) {
        // if (root == null || root.left == null || root.right == null) 
        //     return root;
        
        levelTraverse(root.left, root.right, 0);
        return root;
    }

    private void levelTraverse(TreeNode node1, TreeNode node2, int level) {
        if (node1 == null || node2 == null)
            return;
        
        if (level % 2 == 0) {
            int val = node1.val;
            node1.val = node2.val;
            node2.val = val;
        }

        levelTraverse(node1.left, node2.right, level + 1);
        levelTraverse(node1.right, node2.left, level + 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2415_reverse_odd_levels_of_binary_tree/java/Solution2415_ReverseOddLevelsOfBinaryTree_Approach1Test.java)
- [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2415_reverse_odd_levels_of_binary_tree/java/Solution2415_ReverseOddLevelsOfBinaryTree_Approach2Test.java)
- [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2415_reverse_odd_levels_of_binary_tree/java/Solution2415_ReverseOddLevelsOfBinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
