<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1038 — Binary Search Tree to Greater Sum Tree

### *Trees & Tries · Tree, Depth-First Search, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1038** | 🟡 Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach1.java`](./Solution1038_BinarySearchTreeToGreaterSumTree_Approach1.java) · [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach2.java`](./Solution1038_BinarySearchTreeToGreaterSumTree_Approach2.java) · [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach3.java`](./Solution1038_BinarySearchTreeToGreaterSumTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a Binary Search Tree (BST), convert it to a Greater Tree such that every key of the original BST is changed to the original key plus the sum of all keys greater than the original key in BST.

As a reminder, a _binary search tree_ is a tree that satisfies these constraints:

  * The left subtree of a node contains only nodes with keys **less than** the node's key.
  * The right subtree of a node contains only nodes with keys **greater than** the node's key.
  * Both the left and right subtrees must also be binary search trees.



**Example 1:**

![](./images/lc_1038_binary_search_tree_to_greater_sum_tree_img1.png)
    
    
    **Input:** root = [4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]
    **Output:** [30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]
    

**Example 2:**
    
    
    **Input:** root = [0,null,1]
    **Output:** [1,null,1]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 100]`.
  * `0 <= Node.val <= 100`
  * All the values in the tree are **unique**.



**Note:** This question is the same as 538: <https://leetcode.com/problems/convert-bst-to-greater-tree/>

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach1.java`](./Solution1038_BinarySearchTreeToGreaterSumTree_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**To watch the video please click on "Watch On Youtube" option  available the left bottom corner of the thumbnail.**

<!-- **If you want a video for this question please write in the comments** -->

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To convert a Binary Search Tree (BST) to a Greater Tree, we need to ensure that every node\'s value is updated to the sum of all values greater than or equal to the node\'s value. In a BST, an in-order traversal gives us the nodes in increasing order. To achieve the desired transformation, we need to traverse the tree in reverse in-order (right-root-left), accumulating the sum of the node values as we go.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Reverse In-Order Traversal:**
   - We traverse the BST starting from the rightmost node (which has the largest value) to the leftmost node (which has the smallest value).
   - While traversing, we keep a running total (`sum`) of all the node values we have seen so far.
   - As we visit each node, we update its value by adding the current `sum` to the node\'s value and then update `sum` to this new value.

2. **Recursive Function:**
   - We use a helper function to perform the reverse in-order traversal.
   - This function will be called recursively first on the right subtree, then the current node, and finally on the left subtree.

**Step by Step Explanation**

**Example:**

Input BST:

Steps:
1. Traverse to the rightmost node:
   - Current Node: `8`, `Sum: 0`, `New Node Value: 8`, `Updated Sum: 8`
2. Move to `7`:
   - Current Node: `7`, `Sum: 8`, `New Node Value: 15`, `Updated Sum: 15`
3. Continue to `6`:
   - Current Node: `6`, `Sum: 15`, `New Node Value: 21`, `Updated Sum: 21`
4. Continue to `5`:
   - Current Node: `5`, `Sum: 21`, `New Node Value: 26`, `Updated Sum: 26`
5. Move to `4`:
   - Current Node: `4`, `Sum: 26`, `New Node Value: 30`, `Updated Sum: 30`
6. Continue to `3`:
   - Current Node: `3`, `Sum: 30`, `New Node Value: 33`, `Updated Sum: 33`
7. Move to `2`:
   - Current Node: `2`, `Sum: 33`, `New Node Value: 35`, `Updated Sum: 35`
8. Continue to `1`:
   - Current Node: `1`, `Sum: 35`, `New Node Value: 36`, `Updated Sum: 36`
9. Finally, move to `0`:
   - Current Node: `0`, `Sum: 36`, `New Node Value: 36`, `Updated Sum: 36`

Output BST:

**Complexity**

- **Time Complexity:** `O(n)`, where `n` is the number of nodes in the BST. This is because we visit each node exactly once during the traversal.
- **Space Complexity:** `O(n)` in the worst case due to the recursion stack. However, this can be reduced to `O(h)` where `h` is the height of the tree, if the tree is balanced.

_Explanation source: [original post](https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/solutions/5364556/)_

```java
import java.util.*;

public class Solution1038_BinarySearchTreeToGreaterSumTree_Approach1 {

    public TreeNode bstToGst(TreeNode root) {
        // Store the inorder traversal in an array.
        List<Integer> inorderTraversal = new ArrayList<>();
        inorder(root, inorderTraversal);

        // Reverse the array to get descending order.
        Collections.reverse(inorderTraversal);

        // Modify the values in the tree.
        replaceValues(root, inorderTraversal);
        return root;
    }

    // Perform any traversal of your choice to store node values.
    private void inorder(TreeNode root, List<Integer> inorderTraversal) {
        if (root == null) {
            return;
        }
        inorder(root.left, inorderTraversal);
        inorderTraversal.add(root.val);
        inorder(root.right, inorderTraversal);
    }

    // Function to modify the values in the tree.
    private void replaceValues(TreeNode root, List<Integer> inorderTraversal) {
        if (root == null) {
            return;
        }
        replaceValues(root.left, inorderTraversal);
        replaceValues(root.right, inorderTraversal);

        int nodeSum = 0;
        // Replace node with values greater than the current value.
        for (int i : inorderTraversal) {
            if (i > root.val) {
                nodeSum += i;
            } else {
                break;
            }
        }

        root.val += nodeSum;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach2.java`](./Solution1038_BinarySearchTreeToGreaterSumTree_Approach2.java)

```java
import java.util.*;

public class Solution1038_BinarySearchTreeToGreaterSumTree_Approach2 {

    public TreeNode bstToGst(TreeNode root) {
        int[] nodeSum = new int[1];
        bstToGstHelper(root, nodeSum);
        return root;
    }

    private void bstToGstHelper(TreeNode root, int[] nodeSum) {
        // If root is null, make no changes.
        if (root == null) {
            return;
        }

        bstToGstHelper(root.right, nodeSum);
        nodeSum[0] += root.val;
        // Update the value of root.
        root.val = nodeSum[0];
        bstToGstHelper(root.left, nodeSum);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach3.java`](./Solution1038_BinarySearchTreeToGreaterSumTree_Approach3.java)

```java
import java.util.*;

public class Solution1038_BinarySearchTreeToGreaterSumTree_Approach3 {

    public TreeNode bstToGst(TreeNode root) {
        int nodeSum = 0;
        Stack<TreeNode> st = new Stack<>();
        TreeNode node = root;

        while (!st.empty() || node != null) {
            while (node != null) {
                st.push(node);
                node = node.right;
            }

            // Store the top value of stack in node and pop it.
            node = st.pop();

            // Update value of node.
            nodeSum += node.val;
            node.val = nodeSum;

            // Move to the left child of node.
            node = node.left;
        }
        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1038_binary_search_tree_to_greater_sum_tree/java/Solution1038_BinarySearchTreeToGreaterSumTree_Approach1Test.java)
- [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1038_binary_search_tree_to_greater_sum_tree/java/Solution1038_BinarySearchTreeToGreaterSumTree_Approach2Test.java)
- [`Solution1038_BinarySearchTreeToGreaterSumTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1038_binary_search_tree_to_greater_sum_tree/java/Solution1038_BinarySearchTreeToGreaterSumTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
