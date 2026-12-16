<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1008 — Construct Binary Search Tree from Preorder Traversal

### *Trees & Tries · Array, Stack, Tree, Binary Search Tree, Monotonic Stack, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1008** | 🟡 Medium | Array, Stack, Tree, Binary Search Tree, Monotonic Stack, Binary Tree | [`Solution1008_ConstructBinarySearchTreeFromPreorderTraversal.java`](./Solution1008_ConstructBinarySearchTreeFromPreorderTraversal.java) | [Open Problem](https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers preorder, which represents the **preorder traversal** of a BST (i.e., **binary search tree**), construct the tree and return _its root_.

It is **guaranteed** that there is always possible to find a binary search tree with the given requirements for the given test cases.

A **binary search tree** is a binary tree where for every node, any descendant of `Node.left` has a value **strictly less than** `Node.val`, and any descendant of `Node.right` has a value **strictly greater than** `Node.val`.

A **preorder traversal** of a binary tree displays the value of the node first, then traverses `Node.left`, then traverses `Node.right`.

**Example 1:**

![](./images/lc_1008_construct_binary_search_tree_from_preorder_traversal_img1.png)
    
    
    **Input:** preorder = [8,5,1,7,10,12]
    **Output:** [8,5,10,1,7,null,12]
    

**Example 2:**
    
    
    **Input:** preorder = [1,3]
    **Output:** [1,null,3]
    

**Constraints:**

  * `1 <= preorder.length <= 100`
  * `1 <= preorder[i] <= 1000`
  * All the values of `preorder` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100%✅| 2 Approaches - Easy & Optimal🚀| JAVA/C++/Python/JS | O(n) Time & O(n) Space — [`Solution1008_ConstructBinarySearchTreeFromPreorderTraversal.java`](./Solution1008_ConstructBinarySearchTreeFromPreorderTraversal.java)

#### 📝 Explanation

**Approach 1: Recursion using array ranges 🔍**

**💡 Intuition**

We are given the preorder traversal of a Binary Search Tree (BST), and we need to reconstruct the original BST.

In preorder traversal, nodes are visited in the order: Root → Left → Right.

Since it is a BST:
- All values in the left subtree are smaller than the root.
- All values in the right subtree are greater than the root.

My idea is to take the first element of the current range as the root. Then, find the first element greater than the root, which marks the beginning of the right subtree. All elements before it belong to the left subtree.

I repeat this process recursively to construct the entire BST.

**🚀 Approach**

1. **Base Case:** If `st > end`, the current range is empty, so return `null`.

2. **Create the Root:** The first element of the current preorder range, `pre[st]`, becomes the root of the subtree.

3. **Find the Boundary:** Initialize `i = st + 1` and move forward while `pre[i] < root.val`. This identifies the elements belonging to the left subtree.

4. **Build the Left Subtree:** Recursively construct the left subtree using the range `st + 1` to `i - 1`.

5. **Build the Right Subtree:** Recursively construct the right subtree using the range `i` to `end`.

6. **Return the Root:** After constructing both subtrees, return the root.

**⏱️ Complexity**

- **Time complexity:** $$O(n^2)$$ in the worst case.

  Each recursive call may scan the remaining elements to find the boundary between the left and right subtrees. For a skewed BST, these scans can take `O(n) + O(n-1) + ... + O(1)`, resulting in `O(n²)` time.

  For a reasonably balanced BST, the expected time complexity is `O(n log n)` because each level processes the elements across its subtrees.

- **Space complexity:** $$O(n)$$

  The recursive call stack can reach a depth of `O(n)` for a skewed BST. The constructed tree contains `n` nodes, but the auxiliary space used by the recursion is `O(n)` in the worst case.

**Approach 2: Recursion + upper bound (Optimal)**

**💡 Intuition**

Instead of repeatedly scanning the preorder array to find where the left subtree ends, we can construct the BST using a single index and an upper bound.

In preorder traversal, the root appears before its left and right subtrees. We maintain an index `i` that points to the next element to process.

The `bound` represents the maximum value allowed in the current subtree. If the current element exceeds this bound, it does not belong to the current subtree, so we return `null` without advancing the index.

This allows us to build the BST directly from preorder in a single traversal.

**🚀 Approach**

1. **Initialize the Index:** Set `i = 0` to point to the first element of the preorder array.

2. **Start Building the Tree:** Call `build(preorder, Integer.MAX_VALUE)` because the root has no upper-bound restriction other than the maximum integer value.

3. **Check the Base Case:** If `i == pre.length`, all elements have been processed, so return `null`.

4. **Check the Bound:** If `pre[i] > bound`, the current element cannot belong to this subtree. Return `null` without incrementing `i`, allowing another recursive call to process the same element.

5. **Create the Root:** Create a node using `pre[i]` and increment `i` to move to the next element.

6. **Build the Left Subtree:** Call `build(pre, root.val)`. The left subtree can contain only values smaller than the current root.

7. **Build the Right Subtree:** Call `build(pre, bound)`. The right subtree can contain values greater than the current root but must still respect the upper bound inherited from the parent.

8. **Return the Root:** Once both subtrees are constructed, return the root.

**⏱️ Complexity**

- **Time complexity:** $$O(n)$$

  Each element is processed exactly once. The index only moves forward, and each recursive call performs constant work apart from its recursive calls.

- **Space complexity:** $$O(n)$$

  The recursion stack can reach a depth of `O(n)` when the BST is skewed. Therefore, the worst-case auxiliary space complexity is `O(n)`. For a balanced BST, the recursion stack uses `O(log n)` space.

_Explanation source: [original post](https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/solutions/8580784/)_

```java
import java.util.*;

public class Solution1008_ConstructBinarySearchTreeFromPreorderTraversal {
    public TreeNode bstFromPreorder(int[] preorder) {
        return createBST(preorder, 0, preorder.length - 1);
    }

    private TreeNode createBST(int[] pre, int st, int end){
        if(st > end){
            return null;
        }

        TreeNode root = new TreeNode(pre[st]);

        int i = st + 1;

        while(i <= end && pre[i] < root.val){
            i++;
        }

        root.left = createBST(pre, st + 1, i - 1);
        root.right = createBST(pre, i, end);

        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1008_ConstructBinarySearchTreeFromPreorderTraversalTest.java`](../../../../../../test/java/leetcode/trees/lc_1008_construct_binary_search_tree_from_preorder_traversal/java/Solution1008_ConstructBinarySearchTreeFromPreorderTraversalTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
