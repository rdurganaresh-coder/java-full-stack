[← Back to Trees & Tries](../../README.md)

# 🧩 #971 — Flip Binary Tree To Match Preorder Traversal (Python)

## 📖 Problem Statement

You are given the `root` of a binary tree with `n` nodes, where each node is uniquely assigned a value from `1` to `n`. You are also given a sequence of `n` values `voyage`, which is the **desired** [**pre-order traversal**](https://en.wikipedia.org/wiki/Tree_traversal#Pre-order) of the binary tree.

Any node in the binary tree can be **flipped** by swapping its left and right subtrees. For example, flipping node 1 will have the following effect:

![](../java/images/lc_0971_flip_binary_tree_to_match_preorder_traversal_img1.jpg)

Flip the **smallest** number of nodes so that the **pre-order traversal** of the tree **matches** `voyage`.

Return _a list of the values of all**flipped** nodes. You may return the answer in **any order**. If it is **impossible** to flip the nodes in the tree to make the pre-order traversal match _`voyage` _, return the list_`[-1]`.

**Example 1:**

![](../java/images/lc_0971_flip_binary_tree_to_match_preorder_traversal_img2.png)
    
    
    **Input:** root = [1,2], voyage = [2,1]
    **Output:** [-1]
    **Explanation:** It is impossible to flip the nodes such that the pre-order traversal matches voyage.
    

**Example 2:**

![](../java/images/lc_0971_flip_binary_tree_to_match_preorder_traversal_img3.png)
    
    
    **Input:** root = [1,2,3], voyage = [1,3,2]
    **Output:** [1]
    **Explanation:** Flipping node 1 swaps nodes 2 and 3, so the pre-order traversal matches voyage.

**Example 3:**

![](../java/images/lc_0971_flip_binary_tree_to_match_preorder_traversal_img4.png)
    
    
    **Input:** root = [1,2,3], voyage = [1,2,3]
    **Output:** []
    **Explanation:** The tree's pre-order traversal already matches voyage, so no nodes need to be flipped.
    

**Constraints:**

  * The number of nodes in the tree is `n`.
  * `n == voyage.length`
  * `1 <= n <= 100`
  * `1 <= Node.val, voyage[i] <= n`
  * All the values in the tree are **unique**.
  * All the values in `voyage` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1_test.py`](../../../../../../test/python/trees/lc_0971_flip_binary_tree_to_match_preorder_traversal/Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1_test.py) · [`Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2_test.py`](../../../../../../test/python/trees/lc_0971_flip_binary_tree_to_match_preorder_traversal/Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2_test.py) · [`Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach3_test.py`](../../../../../../test/python/trees/lc_0971_flip_binary_tree_to_match_preorder_traversal/Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1.py`](./Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1.py)

```python
class Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1(object):
    def flipMatchVoyage(self, root, voyage):
        self.flipped = []
        self.i = 0

        def dfs(node):
            if node:
                if node.val != voyage[self.i]:
                    self.flipped = [-1]
                    return
                self.i += 1

                if (self.i < len(voyage) and
                        node.left and node.left.val != voyage[self.i]):
                    self.flipped.append(node.val)
                    dfs(node.right)
                    dfs(node.left)
                else:
                    dfs(node.left)
                    dfs(node.right)

        dfs(root)
        if self.flipped and self.flipped[0] == -1:
            self.flipped = [-1]
        return self.flipped
```

### 🐍 Python 2: python3 — [`Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2.py`](./Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2:
    def flipMatchVoyage(self, root: Optional[TreeNode], voyage: List[int]) -> List[int]:
        flipped_nodes = []

        idx = 0
        def dfs(node):
            nonlocal idx
            if node.val != voyage[idx]:
                # impossible
                return False

            idx += 1
            if node.left and node.right:
                # two children exist
                if voyage[idx] == node.right.val:
                    # flip needed
                    flipped_nodes.append(node.val)
                    if not dfs(node.right):
                        return False
                    if not dfs(node.left):
                        return False
                elif voyage[idx] == node.left.val:
                    # no flip needed
                    if not dfs(node.left):
                        return False
                    if not dfs(node.right):
                        return False
                else:
                    # neither matched
                    return False
            else:
                # only 1 or no child
                if node.left:
                    if not dfs(node.left):
                        return False
                elif node.right:
                    if not dfs(node.right):
                        return False

            return True

        if not dfs(root):
            return [-1]

        return flipped_nodes
```

### 🐍 Python 3: Intuitive Simple Solution || Iterative Pre-order — [`Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach3.py`](./Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach3.py)

#### 📝 Explanation

**Intuition**

We implement iterative pre-order of the tree. At each node during our traversal we check node's value with voyage and its children values with voyage.

If node's value disagrees: we cannot do anything and must return [-1]

if node's child value disagree: we can swap.

Note: When doing pre-order if a node has only one child, then the next value in preorder will come from existent child and therefore must not require any swap.

**Complexity**

- Time complexity: `O(n)`

- Space complexity: `O(h)`

_Explanation source: [original post](https://leetcode.com/problems/flip-binary-tree-to-match-preorder-traversal/solutions/7203591/)_

```python
class Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach3:
    def flipMatchVoyage(self, root, voyage):
        swaps = []
        i = 0
        stack = [root]
        while stack:
            q = stack.pop()

            if not q.val == voyage[i]:
                return [-1]

            if q.left is None and q.right is None:
                pass
            elif q.left is None:
                if not q.right.val == voyage[i+1]:
                    return [-1]
            elif q.right is None:
                if not q.left.val == voyage[i+1]:
                    return [-1]
            else:
                if not q.left.val == voyage[i+1]:
                    q.left, q.right = q.right, q.left
                    swaps.append(q.val)

            if q.right:
                stack.append(q.right)
            if q.left:
                stack.append(q.left)

            i += 1
        return swaps
```
