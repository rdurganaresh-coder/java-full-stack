[← Back to Trees & Tries](../../README.md)

# 🧩 #572 — Subtree of Another Tree (Python)

## 📖 Problem Statement

Given the roots of two binary trees `root` and `subRoot`, return `true` if there is a subtree of `root` with the same structure and node values of` subRoot` and `false` otherwise.

A subtree of a binary tree `tree` is a tree that consists of a node in `tree` and all of this node's descendants. The tree `tree` could also be considered as a subtree of itself.

**Example 1:**

![](../java/images/lc_0572_subtree_of_another_tree_img1.jpg)
    
    
    **Input:** root = [3,4,5,1,2], subRoot = [4,1,2]
    **Output:** true
    

**Example 2:**

![](../java/images/lc_0572_subtree_of_another_tree_img2.jpg)
    
    
    **Input:** root = [3,4,5,1,2,null,null,null,null,0], subRoot = [4,1,2]
    **Output:** false
    

**Constraints:**

  * The number of nodes in the `root` tree is in the range `[1, 2000]`.
  * The number of nodes in the `subRoot` tree is in the range `[1, 1000]`.
  * `-10^4 <= root.val <= 10^4`
  * `-10^4 <= subRoot.val <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0572_SubtreeOfAnotherTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0572_subtree_of_another_tree/Solution0572_SubtreeOfAnotherTree_Approach1_test.py) · [`Solution0572_SubtreeOfAnotherTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0572_subtree_of_another_tree/Solution0572_SubtreeOfAnotherTree_Approach2_test.py)

### 🐍 Python 1: [Animated Video] Easy O(N+M) Serialized Optimal Solution VISUALIZED — [`Solution0572_SubtreeOfAnotherTree_Approach1.py`](./Solution0572_SubtreeOfAnotherTree_Approach1.py)

#### 📝 Explanation

**CodeInMotion Resources**

**Every Leetcode Pattern You Need To Know**

https://www.blog.codeinmotion.io/p/leetcode-patterns

**Blind 75 Animated Playlist**

**Subscribe to YouTube**

---
**Animated Video**

**Intuition #1 - Is Same Tree**

To determine if one tree is a subtree of another, we want to see if there's a node in the larger tree whose entire subtree structure is identical to the smaller tree. If at any point, we match the smaller tree exactly (using a helper method to check equality of two trees), we've found our answer.

**Approach #1**

1. **Leetcode #100: Is Same Tree**: Implement a helper function, **isSameTree**, to check if two binary trees are identical by comparing node values and their respective subtrees.
2. **Traversal**: Recursively traverse the main tree. At each node, check if that node’s subtree is identical to the smaller tree (using **isSameTree**). If true, return true immediately.
3. **Subtrees**: If they are not identical at the current node, recurse into the left and right children of the main tree.

**Complexity #1**

- Time complexity: $$O(n \times m)$$, where \(n\) = number of nodes in **root**, and \(m\) = number of nodes in **subRoot**. In worst case, for each node in **root**, we compare up to all nodes in **subRoot**.
- Space complexity: $$O(h_1 + h_2)$$, where \(h_1, h_2\) are the heights of the two trees, due to recursion stack usage.

**Code #1**

**Intuition #2 - Serialization**

Another way to check if one tree is a subtree of another is to convert each tree into a unique string representation (serialization). If the serialized form of the smaller tree appears as a substring in the larger tree's serialization, then the smaller tree is indeed a subtree.

**Approach #2**

1. **Serialize Both Trees**: Perform a preorder-like traversal and create a string that includes each node’s value and markers for `null` nodes.
2. **Substring Check**: Check if the serialized string of the subRoot is contained in the serialized string of the main root.

**Example Walkthrough #2**

For:
- **root** = [3,4,5,1,2]
- **subRoot** = [4,1,2]

Serialization might produce something like:
- root: `(3,(4,(1,N,N),(2,N,N)),(5,N,N))`
- subRoot: `(4,(1,N,N),(2,N,N))`

Since subRoot's serialization is a substring of root's serialization, return true.

**Complexity #2**

- Time complexity: $$O(n + m)$$ to scan both trees.
- Space complexity: $$O(n + m)$$ for storing the serialized strings.

**Code #2**

**Please thumbs up on the bottom-left corner!<br>It motivates me to create more solutions and videos for you!**

_Explanation source: [original post](https://leetcode.com/problems/subtree-of-another-tree/solutions/6313039/)_

```python
class Solution0572_SubtreeOfAnotherTree_Approach1:
    def isSubtree(self, root: Optional[TreeNode], subRoot: Optional[TreeNode]) -> bool:
        def isSameTree(p, q):
            if not p and not q:
                return True
            if not p or not q:
                return False
            if p.val != q.val:
                return False
            return isSameTree(p.left, q.left) and isSameTree(p.right, q.right)

        def helper(p, q):
            if not p:
                return False
            if isSameTree(p, q):
                return True
            return helper(p.left, q) or helper(p.right, q)

        return helper(root, subRoot)
```

### 🐍 Python 2: NeetCode Python — [`Solution0572_SubtreeOfAnotherTree_Approach2.py`](./Solution0572_SubtreeOfAnotherTree_Approach2.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0572_SubtreeOfAnotherTree_Approach2:
    def isSubtree(self, root: Optional[TreeNode], subRoot: Optional[TreeNode]) -> bool:
        if not subRoot:
            return True
        if not root:
            return False

        if self.isSameTree(root, subRoot):
            return True
        return self.isSubtree(root.left, subRoot) or self.isSubtree(root.right, subRoot)

    def isSameTree(self, p: Optional[TreeNode], q: Optional[TreeNode]) -> bool:
        if not p and not q:
            return True
        if p and q and p.val == q.val:
            return self.isSameTree(p.left, q.left) and self.isSameTree(p.right, q.right)
        else:
            return False
```
