<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #951 — Flip Equivalent Binary Trees

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#951** | 🟡 Medium | Tree, Depth-First Search, Binary Tree | [`Solution0951_FlipEquivalentBinaryTrees_Approach1.java`](./Solution0951_FlipEquivalentBinaryTrees_Approach1.java) · [`Solution0951_FlipEquivalentBinaryTrees_Approach2.java`](./Solution0951_FlipEquivalentBinaryTrees_Approach2.java) · [`Solution0951_FlipEquivalentBinaryTrees_Approach3.java`](./Solution0951_FlipEquivalentBinaryTrees_Approach3.java) | [Open Problem](https://leetcode.com/problems/flip-equivalent-binary-trees/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

For a binary tree **T** , we can define a **flip operation** as follows: choose any node, and swap the left and right child subtrees.

A binary tree **X** is _flip equivalent_ to a binary tree **Y** if and only if we can make **X** equal to **Y** after some number of flip operations.

Given the roots of two binary trees `root1` and `root2`, return `true` if the two trees are flip equivalent or `false` otherwise.

**Example 1:**

![Flipped Trees Diagram](./images/lc_0951_flip_equivalent_binary_trees_img1.png)
    
    
    **Input:** root1 = [1,2,3,4,5,6,null,null,null,7,8], root2 = [1,3,2,null,6,4,5,null,null,null,null,8,7]
    **Output:** true
    **Explanation:** We flipped at nodes with values 1, 3, and 5.
    

**Example 2:**
    
    
    **Input:** root1 = [], root2 = []
    **Output:** true
    

**Example 3:**
    
    
    **Input:** root1 = [], root2 = [1]
    **Output:** false
    

**Constraints:**

  * The number of nodes in each tree is in the range `[0, 100]`.
  * Each tree will have **unique node values** in the range `[0, 99]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0951_FlipEquivalentBinaryTrees_Approach1.java`](./Solution0951_FlipEquivalentBinaryTrees_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Flip Equivalent Binary Trees, asks you to determine if two binary trees are "flip equivalent." Two trees are considered flip equivalent if they are either:

Structurally identical.
Identical after flipping any number of nodes\' children.
Flipping means swapping the left and right children of a node.

We will use recursion to solve this problem. The idea is simple: for any two nodes in the two trees (node1 in root1 and node2 in root2):

If both nodes are null, they are trivially equivalent.
If one node is null and the other is not, or their values are different, they can\'t be equivalent.
Otherwise, we recursively check two possibilities:
Without flipping: The left child of node1 is equivalent to the left child of node2, and the right child of node1 is equivalent to the right child of node2.
With flipping: The left child of node1 is equivalent to the right child of node2, and the right child of node1 is equivalent to the left child of node2.
If one of these two possibilities is true for every node, the trees are flip equivalent.

**Approach**

<!-- Describe your approach to solving the problem. -->
Consider two trees, root1 and root2:

These two trees are flip equivalent because:

The roots (1) are the same.
We need to flip the children of root nodes:
After flipping, the left child of root1 (2) becomes comparable with the right child of root2 (2).
Similarly, the right child of root1 (3) becomes comparable with the left child of root2 (3).
This process continues recursively until all nodes are either matched directly or via flipping.
Walkthrough:
Initial Call:

checker(root1, root2) is called where both nodes have value 1. Since they are equal, we proceed to check their children.
Comparing Left and Right Children of the Roots:

Without flipping: Compare root1.left (2) with root2.left (3). They are not equal.
With flipping: Compare root1.left (2) with root2.right (2). They are equal, so we now recursively compare their children.
Recursively Comparing Children of 2 Nodes:

We now compare root1.left.left (4) with root2.right.left (4). They are equal, and both have no further children, so this check is valid.
Next, compare root1.left.right (5) with root2.right.right (5). They are equal, so we recursively check their children:
Compare 5\'s left child (6) with 5\'s left child (7). They are not equal.
Flip and compare 5\'s left child (6) with 5\'s right child (6). They are equal, so this check is valid.
Comparing the Right Subtree:

After flipping, we compare root1.right (3) with root2.left (3). They are equal, and both have no further children, so this check is valid.
Since all checks are satisfied, the trees are flip equivalent.
**Complexity**

- Time complexity:O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/flip-equivalent-binary-trees/solutions/5960507/)_

```java
import java.util.*;

public class Solution0951_FlipEquivalentBinaryTrees_Approach1 {

    public boolean flipEquiv(TreeNode root1, TreeNode root2) {
        // Both trees are empty
        if (root1 == null && root2 == null) {
            return true;
        }
        // Just one of the trees is empty
        if (root1 == null || root2 == null) {
            return false;
        }
        // Corresponding values differ
        if (root1.val != root2.val) {
            return false;
        }

        // Check if corresponding subtrees are flip equivalent
        boolean noSwap =
            flipEquiv(root1.left, root2.left) &&
            flipEquiv(root1.right, root2.right);
        // Check if opposite subtrees are flip equivalent
        boolean swap =
            flipEquiv(root1.left, root2.right) &&
            flipEquiv(root1.right, root2.left);

        return noSwap || swap;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0951_FlipEquivalentBinaryTrees_Approach2.java`](./Solution0951_FlipEquivalentBinaryTrees_Approach2.java)

```java
import java.util.*;

public class Solution0951_FlipEquivalentBinaryTrees_Approach2 {

    // Checks whether the given pair of nodes should be examined -
    // be pushed into the stack
    public boolean checkNodeValues(TreeNode node1, TreeNode node2) {
        if (node1 == null && node2 == null) return true;
        if (
            node1 != null && node2 != null && node1.val == node2.val
        ) return true;
        return false;
    }

    public boolean flipEquiv(TreeNode root1, TreeNode root2) {
        // Initialize stack to store pairs of nodes
        Stack<TreeNode[]> nodePairStack = new Stack<>();
        nodePairStack.push(new TreeNode[] { root1, root2 });

        // While the stack is not empty:
        while (!nodePairStack.isEmpty()) {
            TreeNode[] current = nodePairStack.pop();
            TreeNode node1 = current[0];
            TreeNode node2 = current[1];

            if (node1 == null && node2 == null) continue;
            if (node1 == null || node2 == null) return false;
            if (node1.val != node2.val) return false;

            // Check both configurations: no swap and swap
            if (
                checkNodeValues(node1.left, node2.left) &&
                checkNodeValues(node1.right, node2.right)
            ) {
                nodePairStack.push(new TreeNode[] { node1.left, node2.left });
                nodePairStack.push(new TreeNode[] { node1.right, node2.right });
            } else if (
                checkNodeValues(node1.left, node2.right) &&
                checkNodeValues(node1.right, node2.left)
            ) {
                nodePairStack.push(new TreeNode[] { node1.left, node2.right });
                nodePairStack.push(new TreeNode[] { node1.right, node2.left });
            } else {
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0951_FlipEquivalentBinaryTrees_Approach3.java`](./Solution0951_FlipEquivalentBinaryTrees_Approach3.java)

```java
import java.util.*;

public class Solution0951_FlipEquivalentBinaryTrees_Approach3 {

    public void findCanonicalForm(TreeNode root) {
        if (root == null) return;

        // Post-order traversal: first bring subtrees into their canonical form
        findCanonicalForm(root.left);
        findCanonicalForm(root.right);

        if (root.right == null) return;

        // Swap subtrees, so that left is non-empty
        if (root.left == null) {
            root.left = root.right;
            root.right = null;
            return;
        }

        TreeNode left = root.left;
        TreeNode right = root.right;
        // Swap subtrees
        if (left.val > right.val) {
            root.left = right;
            root.right = left;
        }
    }

    public boolean areEquivalent(TreeNode root1, TreeNode root2) {
        if (root1 == null && root2 == null) return true;
        if (root1 == null || root2 == null) return false;
        if (root1.val != root2.val) return false;

        return (
            areEquivalent(root1.left, root2.left) &&
            areEquivalent(root1.right, root2.right)
        );
    }

    public boolean flipEquiv(TreeNode root1, TreeNode root2) {
        findCanonicalForm(root1);
        findCanonicalForm(root2);
        return areEquivalent(root1, root2);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0951_FlipEquivalentBinaryTrees_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0951_flip_equivalent_binary_trees/java/Solution0951_FlipEquivalentBinaryTrees_Approach1Test.java)
- [`Solution0951_FlipEquivalentBinaryTrees_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0951_flip_equivalent_binary_trees/java/Solution0951_FlipEquivalentBinaryTrees_Approach2Test.java)
- [`Solution0951_FlipEquivalentBinaryTrees_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0951_flip_equivalent_binary_trees/java/Solution0951_FlipEquivalentBinaryTrees_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
