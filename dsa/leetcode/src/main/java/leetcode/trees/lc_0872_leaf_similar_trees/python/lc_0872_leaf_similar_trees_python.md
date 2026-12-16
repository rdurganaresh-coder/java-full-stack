[← Back to Trees & Tries](../../README.md)

# 🧩 #872 — Leaf-Similar Trees (Python)

## 📖 Problem Statement

Consider all the leaves of a binary tree, from left to right order, the values of those leaves form a **leaf value sequence** _._

![](../java/images/lc_0872_leaf_similar_trees_img1.png)

For example, in the given tree above, the leaf value sequence is `(6, 7, 4, 9, 8)`.

Two binary trees are considered _leaf-similar_ if their leaf value sequence is the same.

Return `true` if and only if the two given trees with head nodes `root1` and `root2` are leaf-similar.

**Example 1:**

![](../java/images/lc_0872_leaf_similar_trees_img2.jpg)
    
    
    **Input:** root1 = [3,5,1,6,2,9,8,null,null,7,4], root2 = [3,5,1,6,7,4,2,null,null,null,null,null,null,9,8]
    **Output:** true
    

**Example 2:**

![](../java/images/lc_0872_leaf_similar_trees_img3.jpg)
    
    
    **Input:** root1 = [1,2,3], root2 = [1,3,2]
    **Output:** false
    

**Constraints:**

  * The number of nodes in each tree will be in the range `[1, 200]`.
  * Both of the given trees will have values in the range `[0, 200]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0872_LeafSimilarTrees_Approach1_test.py`](../../../../../../test/python/trees/lc_0872_leaf_similar_trees/Solution0872_LeafSimilarTrees_Approach1_test.py) · [`Solution0872_LeafSimilarTrees_Approach2_test.py`](../../../../../../test/python/trees/lc_0872_leaf_similar_trees/Solution0872_LeafSimilarTrees_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0872_LeafSimilarTrees_Approach1.py`](./Solution0872_LeafSimilarTrees_Approach1.py)

```python
class Solution0872_LeafSimilarTrees_Approach1:
    def leafSimilar(self, root1, root2):
        def dfs(node):
            if node:
                if not node.left and not node.right:
                    yield node.val
                yield from dfs(node.left)
                yield from dfs(node.right)

        return list(dfs(root1)) == list(dfs(root2))
```

### 🐍 Python 2: ✅ One Line Solution — [`Solution0872_LeafSimilarTrees_Approach2.py`](./Solution0872_LeafSimilarTrees_Approach2.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

Time complexity: $$O(n1^2+n2^2)$$. Space complexity: $$O(n1+n2)$$.

_Explanation source: [original post](https://leetcode.com/problems/leaf-similar-trees/solutions/4534345/)_

```python
class Solution0872_LeafSimilarTrees_Approach2:
    def leafSimilar(self, r1: Optional[TreeNode], r2: Optional[TreeNode]) -> bool:
        return (f:=lambda n:f(n.left)+f(n.right) or [n.val] if n else [])(r1)==f(r2)
```
