<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1382 — Balance a Binary Search Tree

### *Trees & Tries · Divide and Conquer, Greedy, Tree, Depth-First Search, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1382** | 🟡 Medium | Divide and Conquer, Greedy, Tree, Depth-First Search, Binary Search Tree, Binary Tree | [`Solution1382_BalanceABinarySearchTree_Approach1.java`](./Solution1382_BalanceABinarySearchTree_Approach1.java) · [`Solution1382_BalanceABinarySearchTree_Approach2.java`](./Solution1382_BalanceABinarySearchTree_Approach2.java) · [`Solution1382_BalanceABinarySearchTree_Approach3.java`](./Solution1382_BalanceABinarySearchTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/balance-a-binary-search-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary search tree, return _a**balanced** binary search tree with the same node values_. If there is more than one answer, return **any of them**.

A binary search tree is **balanced** if the depth of the two subtrees of every node never differs by more than `1`.

**Example 1:**

![](./images/lc_1382_balance_a_binary_search_tree_img1.jpg)
    
    
    **Input:** root = [1,null,2,null,3,null,4,null,null]
    **Output:** [2,1,3,null,null,null,4]
    **Explanation:** This is not the only correct answer, [3,1,4,null,2] is also correct.
    

**Example 2:**

![](./images/lc_1382_balance_a_binary_search_tree_img2.jpg)
    
    
    **Input:** root = [2,1,3]
    **Output:** [2,1,3]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `1 <= Node.val <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1382_BalanceABinarySearchTree_Approach1.java`](./Solution1382_BalanceABinarySearchTree_Approach1.java)

```java
import java.util.*;

public class Solution1382_BalanceABinarySearchTree_Approach1 {

    public TreeNode balanceBST(TreeNode root) {
        // Create a list to store the inorder traversal of the BST
        List<Integer> inorder = new ArrayList<>();
        inorderTraversal(root, inorder);

        // Construct and return the balanced BST
        return createBalancedBST(inorder, 0, inorder.size() - 1);
    }

    private void inorderTraversal(TreeNode root, List<Integer> inorder) {
        // Perform an inorder traversal to store the elements in sorted order
        if (root == null) return;
        inorderTraversal(root.left, inorder);
        inorder.add(root.val);
        inorderTraversal(root.right, inorder);
    }

    private TreeNode createBalancedBST(
        List<Integer> inorder,
        int start,
        int end
    ) {
        // Base case: if the start index is greater than the end index, return null
        if (start > end) return null;

        // Find the middle element of the current range
        int mid = start + (end - start) / 2;

        // Recursively construct the left and right subtrees
        TreeNode leftSubtree = createBalancedBST(inorder, start, mid - 1);
        TreeNode rightSubtree = createBalancedBST(inorder, mid + 1, end);

        // Create a new node with the middle element and attach the subtrees
        TreeNode node = new TreeNode(
            inorder.get(mid),
            leftSubtree,
            rightSubtree
        );
        return node;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1382_BalanceABinarySearchTree_Approach2.java`](./Solution1382_BalanceABinarySearchTree_Approach2.java)

```java
import java.util.*;

public class Solution1382_BalanceABinarySearchTree_Approach2 {

    public TreeNode balanceBST(TreeNode root) {
        if (root == null) return null;

        // Step 1: Create the backbone (vine)
        // Temporary dummy node
        TreeNode vineHead = new TreeNode(0);
        vineHead.right = root;
        TreeNode current = vineHead;
        while (current.right != null) {
            if (current.right.left != null) {
                rightRotate(current, current.right);
            } else {
                current = current.right;
            }
        }

        // Step 2: Count the nodes
        int nodeCount = 0;
        current = vineHead.right;
        while (current != null) {
            ++nodeCount;
            current = current.right;
        }

        // Step 3: Create a balanced BST
        int m =
            (int) Math.pow(
                2,
                Math.floor(Math.log(nodeCount + 1) / Math.log(2))
            ) -
            1;
        makeRotations(vineHead, nodeCount - m);
        while (m > 1) {
            m /= 2;
            makeRotations(vineHead, m);
        }

        TreeNode balancedRoot = vineHead.right;
        return balancedRoot;
    }

    // Function to perform a right rotation
    private void rightRotate(TreeNode parent, TreeNode node) {
        TreeNode tmp = node.left;
        node.left = tmp.right;
        tmp.right = node;
        parent.right = tmp;
    }

    // Function to perform a left rotation
    private void leftRotate(TreeNode parent, TreeNode node) {
        TreeNode tmp = node.right;
        node.right = tmp.left;
        tmp.left = node;
        parent.right = tmp;
    }

    // Function to perform a series of left rotations to balance the vine
    private void makeRotations(TreeNode vineHead, int count) {
        TreeNode current = vineHead;
        for (int i = 0; i < count; ++i) {
            TreeNode tmp = current.right;
            leftRotate(current, tmp);
            current = current.right;
        }
    }
}
```

### 💡 Approach 3: Simple & Easy 🦉 — [`Solution1382_BalanceABinarySearchTree_Approach3.java`](./Solution1382_BalanceABinarySearchTree_Approach3.java)

#### 📝 Explanation

First, we traverse the given BST in-order and store all node values in a list. This gives us the elements exactly as they would appear in a sorted array.

Next, we rebuild the tree from this sorted list in a way that guarantees balance. We always pick the middle element of the current range as the root. Everything to the left of the middle becomes the left subtree, and everything to the right becomes the right subtree. We repeat this process recursively.

Choosing the middle element at each step ensures that the left and right subtrees are as equal in size as possible, which makes the resulting BST height-balanced.

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/balance-a-binary-search-tree/solutions/7564441/)_

```java
import java.util.*;

public class Solution1382_BalanceABinarySearchTree_Approach3 {
    public void inorder(TreeNode node, List<Integer> vals) {
        if (node == null) return;
        inorder(node.left, vals);
        vals.add(node.val);
        inorder(node.right, vals);
    }
    public TreeNode build(List<Integer> vals, int l, int r) {
        if (l > r) return null;
        int mid = (l + r) / 2;
        TreeNode node = new TreeNode(vals.get(mid));
        node.left  = build(vals, l, mid - 1);
        node.right = build(vals, mid + 1, r);
        return node;
    }
    public TreeNode balanceBST(TreeNode root) {
        List<Integer> vals = new ArrayList<>();
        inorder(root, vals);
        return build(vals, 0, vals.size() - 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1382_BalanceABinarySearchTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1382_balance_a_binary_search_tree/java/Solution1382_BalanceABinarySearchTree_Approach1Test.java)
- [`Solution1382_BalanceABinarySearchTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1382_balance_a_binary_search_tree/java/Solution1382_BalanceABinarySearchTree_Approach2Test.java)
- [`Solution1382_BalanceABinarySearchTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1382_balance_a_binary_search_tree/java/Solution1382_BalanceABinarySearchTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
