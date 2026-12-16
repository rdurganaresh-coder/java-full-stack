[← Back to Trees & Tries](../../README.md)

# 🧩 #998 — Maximum Binary Tree II (Python)

## 📖 Problem Statement

A **maximum tree** is a tree where every node has a value greater than any other value in its subtree.

You are given the `root` of a maximum binary tree and an integer `val`.

Just as in the [previous problem](https://leetcode.com/problems/maximum-binary-tree/), the given tree was constructed from a list `a` (`root = Construct(a)`) recursively with the following `Construct(a)` routine:

  * If `a` is empty, return `null`.
  * Otherwise, let `a[i]` be the largest element of `a`. Create a `root` node with the value `a[i]`.
  * The left child of `root` will be `Construct([a[0], a[1], ..., a[i - 1]])`.
  * The right child of `root` will be `Construct([a[i + 1], a[i + 2], ..., a[a.length - 1]])`.
  * Return `root`.



Note that we were not given `a` directly, only a root node `root = Construct(a)`.

Suppose `b` is a copy of `a` with the value `val` appended to it. It is guaranteed that `b` has unique values.

Return `Construct(b)`.

**Example 1:**

![](../java/images/lc_0998_maximum_binary_tree_ii_img1.jpg)
    
    
    **Input:** root = [4,1,3,null,null,2], val = 5
    **Output:** [5,4,null,1,3,null,null,2]
    **Explanation:** a = [1,4,2,3], b = [1,4,2,3,5]
    

**Example 2:**

![](../java/images/lc_0998_maximum_binary_tree_ii_img2.jpg)
    
    
    **Input:** root = [5,2,4,null,1], val = 3
    **Output:** [5,2,4,null,1,null,3]
    **Explanation:** a = [2,1,5,4], b = [2,1,5,4,3]
    

**Example 3:**

![](../java/images/lc_0998_maximum_binary_tree_ii_img3.jpg)
    
    
    **Input:** root = [5,2,3,null,1], val = 4
    **Output:** [5,2,4,null,1,3]
    **Explanation:** a = [2,1,5,3], b = [2,1,5,3,4]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 100]`.
  * `1 <= Node.val <= 100`
  * All the values of the tree are **unique**.
  * `1 <= val <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0998_MaximumBinaryTreeIi_Approach1_test.py`](../../../../../../test/python/trees/lc_0998_maximum_binary_tree_ii/Solution0998_MaximumBinaryTreeIi_Approach1_test.py) · [`Solution0998_MaximumBinaryTreeIi_Approach2_test.py`](../../../../../../test/python/trees/lc_0998_maximum_binary_tree_ii/Solution0998_MaximumBinaryTreeIi_Approach2_test.py)

### 🐍 Python 1: Python, 0(N) solution — [`Solution0998_MaximumBinaryTreeIi_Approach1.py`](./Solution0998_MaximumBinaryTreeIi_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Reverse engineer Maximum Binary Tree - I
**Approach**

<!-- Describe your approach to solving the problem. -->
Since we are appending val to the original array, we'd want to check recursively if the current node's val is > val. If yes, we traverse the right subtree. If not, we just create a new node and append the current subtree to its left.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(N)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
0(1), disregarding the stack space

_Explanation source: [original post](https://leetcode.com/problems/maximum-binary-tree-ii/solutions/8308664/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0998_MaximumBinaryTreeIi_Approach1:

    def insertIntoMaxTree(self, root: Optional[TreeNode], val: int) -> Optional[TreeNode]:

        def dfs(node):
            if not node:
                return TreeNode(val)
            if node.val > val:
                node.right = dfs(node.right)
                return node
            temp = TreeNode(val)
            temp.left = node
            return temp
        return dfs(root)
```

### 🐍 Python 2: Python 3 Solution | Beats 100% | Easy to Understand and Intuitive  — [`Solution0998_MaximumBinaryTreeIi_Approach2.py`](./Solution0998_MaximumBinaryTreeIi_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem builds on the idea of [Maximum Binary Tree](https://leetcode.com/problems/maximum-binary-tree/description/).

In a maximum binary tree:
  * The **largest element** is always the root.
  * The left subtree is built from elements **before** the maximum.
  * The right subtree is built from elements **after** the maximum.

In this problem, we are told that:
>The new value `val` was appended to the end of the original array.

That means:
  * The structure of the existing tree is valid.
  * We only need to insert `val` as if it were added to the end of the array.

**Key Observation**
When adding a value to the end of the array:
  * It can only affect the **rightmost path** of the tree.
  * We never need to traverse the left subtree.
  * We move along the **right children only**.

If `val` is greater than the root:
  * It becomes the new root.
  * The entire tree becomes its left subtree.

Otherwise:
  * We walk down the right side until we find the correct insertion point.
  * We insert `val` while preserving the max-heap property.

This guarantees correctness in **O(n)** time.

**Approach**

1. If `val > root.val`:
    * Create a new node.
    * Set `root` as its left child.
    * Return the new node.
2. Otherwise:
    * Traverse down the **right subtree**.
    * Stop when the next right node has a value smaller than `val`.
    * Insert `val` there:
        * Its left child becomes the previous right child.
        * It becomes the new right child.

**Why This Works**

Because the new value is appended to the end of the array:
  * It can only modify the structure along the **rightmost chain**.
  * The left subtree remains unaffected.
  * The tree maintains the maximum-binary-tree property after insertion.

**Complexity**

- Time complexity: $$O(n)$$
In the worst case, we traverse the height of the tree.

- Space complexity: $$O(1)$$
No extra data structures are used (ignoring recursion stack).

_Explanation source: [original post](https://leetcode.com/problems/maximum-binary-tree-ii/solutions/7648680/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0998_MaximumBinaryTreeIi_Approach2:
    def insertIntoMaxTree(self, root: Optional[TreeNode], val: int) -> Optional[TreeNode]:
        newNode = TreeNode(val)

        if val>root.val:
            newNode.left = root
            return newNode

        curr = root

        while curr.right and curr.right.val>val:
            curr=curr.right
        newNode.left = curr.right
        curr.right = newNode

        return root
```
