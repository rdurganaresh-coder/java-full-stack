<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #700 — Search in a Binary Search Tree

### *Trees & Tries · Tree, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#700** | 🟢 Easy | Tree, Binary Search Tree, Binary Tree | [`Solution0700_SearchInABinarySearchTree_Approach1.java`](./Solution0700_SearchInABinarySearchTree_Approach1.java) · [`Solution0700_SearchInABinarySearchTree_Approach2.java`](./Solution0700_SearchInABinarySearchTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/search-in-a-binary-search-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary search tree (BST) and an integer `val`.

Find the node in the BST that the node's value equals `val` and return the subtree rooted with that node. If such a node does not exist, return `null`.

**Example 1:**

![](./images/lc_0700_search_in_a_binary_search_tree_img1.jpg)
    
    
    **Input:** root = [4,2,7,1,3], val = 2
    **Output:** [2,1,3]
    

**Example 2:**

![](./images/lc_0700_search_in_a_binary_search_tree_img2.jpg)
    
    
    **Input:** root = [4,2,7,1,3], val = 5
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 5000]`.
  * `1 <= Node.val <= 10^7`
  * `root` is a binary search tree.
  * `1 <= val <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: 2 approach with great explanation. Beats 84% user.  Recursive and Looping — [`Solution0700_SearchInABinarySearchTree_Approach1.java`](./Solution0700_SearchInABinarySearchTree_Approach1.java)

#### 📝 Explanation

**✅ ⬆️ --- Soln -  1 ---  ⬆ ♻️**

**🤩 Intuition and Approach - Recursive 🥳**

the searchBST function is a recursive function that searches for a specific target value in a binary search tree (BST). The function starts its search from the root of the BST and traverses down the tree based on the comparison of the target value with the values of nodes. If the target value is found in the tree, the function returns the corresponding TreeNode*, otherwise, it returns NULL to indicate that the target value is not present in the BST.

**Complexity**

- Time complexity: O(log n)

- Space complexity: O(log n)

**⬆️✅---  Soln - 2  --- 🥳**

**🤩 Intuition and Approach ♻️**

while loop to traverse the binary search tree iteratively, moving to the left or right subtree based on the comparison of the target value with the values of nodes. If the target value is found in the tree, the function returns the corresponding TreeNode*, otherwise, it returns NULL to indicate that the target value is not present in the BST.

_Explanation source: [original post](https://leetcode.com/problems/search-in-a-binary-search-tree/solutions/3794032/)_

```java
import java.util.*;

public class Solution0700_SearchInABinarySearchTree_Approach1 {
public:
    TreeNode* searchBST(TreeNode* root, int target) {

        // If the root is null (i.e., the tree is empty) or we have reached a leaf node,
        // we cannot find the target in the tree, so we return null.
        if (root == NULL) return NULL;

        // If the current node's value is equal to the target value,
        // then we have found the node containing the target value, so we return this node.
        if (root->val == target) return root;

        // If the target value is lesser than the current node's value,
        // we need to search in the left subtree of the current node.
        // So we recursively call the searchBST function with the left child of the current node.
        else if(root->val > target) return searchBST(root->left,target);

        // If the target value is greater than the current node's value,
        // we need to search in the right subtree of the current node.
        // So we recursively call the searchBST function with the right child of the current node.
        else return searchBST(root->right, target);

        
    }
};
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0700_SearchInABinarySearchTree_Approach2.java`](./Solution0700_SearchInABinarySearchTree_Approach2.java)

```java
import java.util.*;

public class Solution0700_SearchInABinarySearchTree_Approach2 {
    public TreeNode searchBST(TreeNode root, int val) {
        if (root == null) {
            return root;
        } else if (root.val < val) {
            return searchBST(root.right, val);
        } else if (root.val > val) {
            return searchBST(root.left, val);
        }
        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0700_SearchInABinarySearchTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0700_search_in_a_binary_search_tree/java/Solution0700_SearchInABinarySearchTree_Approach1Test.java)
- [`Solution0700_SearchInABinarySearchTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0700_search_in_a_binary_search_tree/java/Solution0700_SearchInABinarySearchTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
