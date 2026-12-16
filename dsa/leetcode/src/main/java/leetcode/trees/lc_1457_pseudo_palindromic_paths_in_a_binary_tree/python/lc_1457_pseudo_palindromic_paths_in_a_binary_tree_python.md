[← Back to Trees & Tries](../../README.md)

# 🧩 #1457 — Pseudo-Palindromic Paths in a Binary Tree (Python)

## 📖 Problem Statement

Given a binary tree where node values are digits from 1 to 9. A path in the binary tree is said to be **pseudo-palindromic** if at least one permutation of the node values in the path is a palindrome.

_Return the number of**pseudo-palindromic** paths going from the root node to leaf nodes._

**Example 1:**

![](../java/images/lc_1457_pseudo_palindromic_paths_in_a_binary_tree_img1.png)
    
    
    **Input:** root = [2,3,1,3,1,null,1]
    **Output:** 2 
    **Explanation:** The figure above represents the given binary tree. There are three paths going from the root node to leaf nodes: the red path [2,3,3], the green path [2,1,1], and the path [2,3,1]. Among these paths only red path and green path are pseudo-palindromic paths since the red path [2,3,3] can be rearranged in [3,2,3] (palindrome) and the green path [2,1,1] can be rearranged in [1,2,1] (palindrome).
    

**Example 2:**

**![](../java/images/lc_1457_pseudo_palindromic_paths_in_a_binary_tree_img2.png)**
    
    
    **Input:** root = [2,1,1,1,3,null,null,null,null,null,1]
    **Output:** 1 
    **Explanation:** The figure above represents the given binary tree. There are three paths going from the root node to leaf nodes: the green path [2,1,1], the path [2,1,3,1], and the path [2,1]. Among these paths only the green path is pseudo-palindromic since [2,1,1] can be rearranged in [1,2,1] (palindrome).
    

**Example 3:**
    
    
    **Input:** root = [9]
    **Output:** 1
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1457_PseudoPalindromicPathsInABinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_1457_pseudo_palindromic_paths_in_a_binary_tree/Solution1457_PseudoPalindromicPathsInABinaryTree_Approach1_test.py) · [`Solution1457_PseudoPalindromicPathsInABinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_1457_pseudo_palindromic_paths_in_a_binary_tree/Solution1457_PseudoPalindromicPathsInABinaryTree_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1457_PseudoPalindromicPathsInABinaryTree_Approach1.py`](./Solution1457_PseudoPalindromicPathsInABinaryTree_Approach1.py)

```python
class Solution1457_PseudoPalindromicPathsInABinaryTree_Approach1:
    def pseudoPalindromicPaths (self, root: TreeNode) -> int:
        count = 0

        stack = [(root, 0) ]
        while stack:
            node, path = stack.pop()
            if node is not None:
                # compute occurences of each digit 
                # in the corresponding register
                path = path ^ (1 << node.val)
                # if it's a leaf, check if the path is pseudo-palindromic
                if node.left is None and node.right is None:
                    # check if at most one digit has an odd frequency
                    if path & (path - 1) == 0:
                        count += 1
                else:
                    stack.append((node.right, path))
                    stack.append((node.left, path))

        return count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1457_PseudoPalindromicPathsInABinaryTree_Approach2.py`](./Solution1457_PseudoPalindromicPathsInABinaryTree_Approach2.py)

```python
class Solution1457_PseudoPalindromicPathsInABinaryTree_Approach2:
    def pseudoPalindromicPaths (self, root: TreeNode) -> int:
        def preorder(node, path):
            nonlocal count
            if node:
                # compute occurences of each digit 
                # in the corresponding register
                path = path ^ (1 << node.val)
                # if it's a leaf, check if the path is pseudo-palindromic
                if node.left is None and node.right is None:
                    # check if at most one digit has an odd frequency
                    if path & (path - 1) == 0:
                        count += 1
                else:                    
                    preorder(node.left, path)
                    preorder(node.right, path) 

        count = 0
        preorder(root, 0)
        return count
```
