<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #538 — Convert BST to Greater Tree

### *Trees & Tries · Tree, Depth-First Search, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#538** | 🟡 Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | [`Solution0538_ConvertBstToGreaterTree_Approach1.java`](./Solution0538_ConvertBstToGreaterTree_Approach1.java) · [`Solution0538_ConvertBstToGreaterTree_Approach2.java`](./Solution0538_ConvertBstToGreaterTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/convert-bst-to-greater-tree/) |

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

![](./images/lc_0538_convert_bst_to_greater_tree_img1.png)
    
    
    **Input:** root = [4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]
    **Output:** [30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]
    

**Example 2:**
    
    
    **Input:** root = [0,null,1]
    **Output:** [1,null,1]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `-10^4 <= Node.val <= 10^4`
  * All the values in the tree are **unique**.
  * `root` is guaranteed to be a valid binary search tree.



**Note:** This question is the same as 1038: <https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/>

---

## ☕ Java Solutions

### 💡 Approach 1: 🌳 Convert BST to Greater Tree using Reverse Inorder Traversal — [`Solution0538_ConvertBstToGreaterTree_Approach1.java`](./Solution0538_ConvertBstToGreaterTree_Approach1.java)

#### 📝 Explanation

**Intuition**

Binary Search Tree (BST) ki ek important property hoti hai:

👉 Inorder traversal (left → root → right) = sorted order

Toh agar hume har node ko uske equal ya greater nodes ke sum se replace karna hai,
toh hume traversal ko reverse karna padega:

👉 Reverse Inorder (right → root → left)

Isse hum largest se smallest nodes process karte hain aur ek running sum maintain kar sakte hain.
**Approach**

1. Ek global variable sum maintain karo (initially 0)
1. Tree ko reverse inorder me traverse karo:
    - Pehle right subtree (bade values)
    - Phir current node
    - Phir left subtree
1. Har node pe:
    - sum += root.val
    - root.val = sum
1. Final tree return karo

👉 Is tarah har node me usse bade sabhi nodes ka sum include ho jata hai.
**Complexity**

- Time complexity: **O(N)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(h)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/convert-bst-to-greater-tree/solutions/7685781/)_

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
public class Solution0538_ConvertBstToGreaterTree_Approach1 {
    int sum  = 0;
    public TreeNode convertBST(TreeNode root) {
        if(root==null){
            return null;
        }
        convertBST(root.right);
        sum += root.val;
        root.val = sum;
        convertBST(root.left);
        return root;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0538_ConvertBstToGreaterTree_Approach2.java`](./Solution0538_ConvertBstToGreaterTree_Approach2.java)

```java
import java.util.*;

// Recursive solution
public class Solution0538_ConvertBstToGreaterTree_Approach2 {
    private int curSum = 0;

    public TreeNode convertBST(TreeNode root) {
         convertBSTRecursive(root);
         return root;
    }

    private void convertBSTRecursive(TreeNode node) {
        if (node == null) {
            return;
        }

        convertBSTRecursive(node.right);
        int temp = node.val;
        node.val += curSum;
        curSum += temp;
        convertBSTRecursive(node.left);
    }
}

// Iterative solution
class Solution {
    public TreeNode convertBST(TreeNode root) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode cur = root;

        int curSum = 0;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.right;
            }
            cur = stack.pop();
            cur.val += curSum;
            curSum = cur.val;
            cur = cur.left;
        }

        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0538_ConvertBstToGreaterTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0538_convert_bst_to_greater_tree/java/Solution0538_ConvertBstToGreaterTree_Approach1Test.java)
- [`Solution0538_ConvertBstToGreaterTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0538_convert_bst_to_greater_tree/java/Solution0538_ConvertBstToGreaterTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
